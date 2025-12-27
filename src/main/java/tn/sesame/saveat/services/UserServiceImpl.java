package tn.sesame.saveat.services;

import tn.sesame.saveat.DTO.*;
import tn.sesame.saveat.entity.User;
import tn.sesame.saveat.entity.UserRole;
import tn.sesame.saveat.exceptions.*;
import tn.sesame.saveat.repository.UserRepository;
import tn.sesame.saveat.utils.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements IUserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final EmailService emailService;
    
    @Override
    public AuthResponse register(RegisterDTO registerDTO) {
        // Check if email exists
        if (userRepository.existsByEmail(registerDTO.getEmail())) {
            throw new EmailAlreadyExistsException("Email already registered");
        }
        
        // Create user
        User user = new User();
        user.setName(registerDTO.getName());
        user.setEmail(registerDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setRole(registerDTO.getRole() != null ? registerDTO.getRole() : UserRole.CUSTOMER);
        user.setPhone(registerDTO.getPhone());
        user.setAddress(registerDTO.getAddress());
        user.setCreatedAt(new Date());
        user.setEnabled(true);
        
        User savedUser = userRepository.save(user);
        
        // Generate JWT token
        String token = jwtTokenProvider.generateToken(savedUser);
        
        // Convert to DTO
        UserResponseDTO userDTO = convertToDTO(savedUser);
        
        return AuthResponse.builder()
            .token(token)
            .user(userDTO)
            .message("Registration successful")
            .build();
    }

    @Override
    public AuthResponse login(LoginDTO loginDTO) {
        // Validate input
        if (loginDTO == null || loginDTO.getEmail() == null || loginDTO.getEmail().trim().isEmpty()) {
            throw new AuthenticationException("Email is required");
        }
        if (loginDTO.getPassword() == null || loginDTO.getPassword().trim().isEmpty()) {
            throw new AuthenticationException("Password is required");
        }

        String email = loginDTO.getEmail().trim();
        String password = loginDTO.getPassword();

        // Find user by email
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new AuthenticationException("Invalid email or password"));

        // Check if user is enabled before password check
        if (!Boolean.TRUE.equals(user.getEnabled())) {
            throw new AuthenticationException("Account is disabled");
        }

        // Check password
        if (user.getPassword() == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new AuthenticationException("Invalid email or password");
        }

        // Update last login
        user.setLastLogin(new Date());
        userRepository.save(user);

        // Generate token
        String token = jwtTokenProvider.generateToken(user);

        // Convert to DTO
        UserResponseDTO userDTO = convertToDTO(user);

        return AuthResponse.builder()
            .token(token)
            .user(userDTO)
            .message("Login successful")
            .build();
    }

    @Override
    public void changePassword(Long userId, ChangePasswordDTO changePasswordDTO) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        // Verify current password
        if (!passwordEncoder.matches(changePasswordDTO.getCurrentPassword(), user.getPassword())) {
            throw new AuthenticationException("Current password is incorrect");
        }
        
        // Update password
        user.setPassword(passwordEncoder.encode(changePasswordDTO.getNewPassword()));
        userRepository.save(user);
    }
    
    @Override
    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        
        // Generate reset token
        String resetToken = UUID.randomUUID().toString();
        user.setResetToken(resetToken);
        user.setResetTokenExpiry(Date.from(Instant.now().plus(1, ChronoUnit.HOURS)));
        userRepository.save(user);
        
        // Send reset email
        emailService.sendPasswordResetEmail(email, resetToken);
    }
    
    @Override
    public void resetPassword(ResetPasswordDTO resetPasswordDTO) {
        User user = userRepository.findByResetToken(resetPasswordDTO.getToken())
            .orElseThrow(() -> new InvalidTokenException("Invalid or expired token"));
        
        // Check token expiry
        if (user.getResetTokenExpiry().before(new Date())) {
            throw new InvalidTokenException("Token has expired");
        }
        
        // Update password and clear token
        user.setPassword(passwordEncoder.encode(resetPasswordDTO.getNewPassword()));
        user.setResetToken(null);
        user.setResetTokenExpiry(null);
        userRepository.save(user);
    }
    
    // Helper method to convert User to DTO
    private UserResponseDTO convertToDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setUserId(user.getUserId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setPhone(user.getPhone());
        dto.setAddress(user.getAddress());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
    
    // Other methods implementation...

    @Override
    public void logout(String token) {
        // Minimal logout implementation: in a stateless JWT setup there is no server-side session to clear.
        // If token blacklist is used, add token to blacklist here. For now, do nothing.
    }

    @Override
    public UserResponseDTO getProfile(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return convertToDTO(user);
    }

    @Override
    public UserResponseDTO updateProfile(Long userId, UpdateProfileDTO updateProfileDTO) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (updateProfileDTO.getName() != null) user.setName(updateProfileDTO.getName());
        if (updateProfileDTO.getPhone() != null) user.setPhone(updateProfileDTO.getPhone());
        if (updateProfileDTO.getAddress() != null) user.setAddress(updateProfileDTO.getAddress());

        User saved = userRepository.save(user);
        return convertToDTO(saved);
    }

    @Override
    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found");
        }
        userRepository.deleteById(userId);
    }

    @Override
    public UserResponseDTO getUserById(Long userId) {
        return getProfile(userId);
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO updateUserRole(Long userId, UserRole role) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setRole(role);
        User saved = userRepository.save(user);
        return convertToDTO(saved);
    }
}