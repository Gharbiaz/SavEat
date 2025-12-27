package tn.sesame.saveat.services;

import tn.sesame.saveat.DTO.*;
import tn.sesame.saveat.entity.User;
import tn.sesame.saveat.entity.UserRole;

import java.util.List;

public interface IUserService {
    // Auth methods
    AuthResponse register(RegisterDTO registerDTO);
    AuthResponse login(LoginDTO loginDTO);
    void logout(String token);
    void changePassword(Long userId, ChangePasswordDTO changePasswordDTO);
    void forgotPassword(String email);
    void resetPassword(ResetPasswordDTO resetPasswordDTO);
    
    // User management
    UserResponseDTO getProfile(Long userId);
    UserResponseDTO updateProfile(Long userId, UpdateProfileDTO updateProfileDTO);
    void deleteUser(Long userId);
    UserResponseDTO getUserById(Long userId);
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO updateUserRole(Long userId, UserRole role);
}