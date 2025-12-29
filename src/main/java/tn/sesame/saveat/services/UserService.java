package tn.sesame.saveat.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tn.sesame.saveat.DTO.*;
import tn.sesame.saveat.entity.User;
import tn.sesame.saveat.entity.UserRole;
import tn.sesame.saveat.repository.UserRepository;
import tn.sesame.saveat.utils.JwtTokenProvider;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

        private final AuthenticationManager authenticationManager;
        private final JwtTokenProvider jwtTokenProvider;
        private final PasswordEncoder passwordEncoder;
        private final UserRepository userRepository;

        // ================= REGISTER =================
        @Override
        public AuthResponse register(RegisterDTO dto) {

                if (userRepository.existsByEmail(dto.getEmail())) {
                        throw new RuntimeException("Email already exists");
                }

                User user = new User();
                user.setName(dto.getName());
                user.setEmail(dto.getEmail());
                user.setPassword(passwordEncoder.encode(dto.getPassword()));
                user.setPhone(dto.getPhone());
                user.setAddress(dto.getAddress());
                user.setCreatedAt(new Date());
                user.setEnabled(true);

                // 🔐 Rôle par défaut ou spécifié
                if (dto.getRole() != null) {
                        // Interdire le signup direct en ADMIN
                        if(dto.getRole() == UserRole.ADMIN){
                                throw new RuntimeException("Cannot signup as ADMIN");
                        }
                        user.setRole(dto.getRole());
                } else {
                        user.setRole(UserRole.CUSTOMER); // rôle par défaut
                }

                userRepository.save(user);

                UserDetails userDetails = org.springframework.security.core.userdetails.User
                        .withUsername(user.getEmail())
                        .password(user.getPassword())
                        .roles(user.getRole().name())
                        .build();

                String token = jwtTokenProvider.generateToken(userDetails);

                return new AuthResponse(
                        token,
                        user.getUserId(),
                        user.getRole().name(),
                        user.getEmail(),
                        user.getAddress());
        }

        // ================= LOGIN =================
        @Override
        public AuthResponse login(LoginDTO dto) {

                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                dto.getEmail(),
                                dto.getPassword()));

                User user = userRepository.findByEmail(dto.getEmail())
                        .orElseThrow(() -> new RuntimeException("User not found"));

                // ✅ Autoriser CUSTOMER, STORE_OWNER et ADMIN
                List<UserRole> allowedRoles = List.of(UserRole.CUSTOMER, UserRole.STORE_OWNER, UserRole.ADMIN);
                if (!allowedRoles.contains(user.getRole())) {
                        throw new RuntimeException("Access Denied");
                }

                // Update Last Login
                user.setLastLogin(new Date());
                userRepository.save(user);

                UserDetails userDetails = org.springframework.security.core.userdetails.User
                        .withUsername(user.getEmail())
                        .password(user.getPassword())
                        .roles(user.getRole().name())
                        .build();

                String token = jwtTokenProvider.generateToken(userDetails);

                return new AuthResponse(
                        token,
                        user.getUserId(),
                        user.getRole().name(),
                        user.getEmail(),
                        user.getAddress());
        }

        // ================= GET ALL USERS =================
        @Override
        public List<UserResponseDTO> getAllUsers() {
                return userRepository.findAll()
                        .stream()
                        .map(u -> new UserResponseDTO(
                                u.getUserId(),
                                u.getName(),
                                u.getEmail(),
                                u.getRole()))
                        .collect(Collectors.toList());
        }

        // ================= GET USER BY ID =================
        @Override
        public UserResponseDTO getUserById(Long id) {
                User user = userRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("User not found"));

                return new UserResponseDTO(
                        user.getUserId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole());
        }

        // ================= GET USER BY EMAIL =================
        @Override
        public UserResponseDTO getUserByUsername(String email) {
                User user = userRepository.findByEmail(email)
                        .orElseThrow(() -> new RuntimeException("User not found"));

                return new UserResponseDTO(
                        user.getUserId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole());
        }

        // ================= UPDATE PROFILE =================
        @Override
        public UserResponseDTO updateProfile(Long id, UpdateProfileDTO dto) {

                User user = userRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("User not found"));

                if (dto.getName() != null)
                        user.setName(dto.getName());
                if (dto.getPhone() != null)
                        user.setPhone(dto.getPhone());
                if (dto.getAddress() != null)
                        user.setAddress(dto.getAddress());

                userRepository.save(user);

                return new UserResponseDTO(
                        user.getUserId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole());
        }

        // ================= DELETE USER =================
        @Override
        public void deleteUser(Long id) {
                if (!userRepository.existsById(id)) {
                        throw new RuntimeException("User not found");
                }
                userRepository.deleteById(id);
        }

        // ================= UPDATE USER ROLE =================
        @Override
        public UserResponseDTO updateUserRole(Long id, UserRole role) {

                User user = userRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("User not found"));

                user.setRole(role);
                userRepository.save(user);

                return new UserResponseDTO(
                        user.getUserId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole());
        }
}
