package tn.sesame.saveat.services;

import tn.sesame.saveat.DTO.*;
import tn.sesame.saveat.entity.UserRole;

import java.util.List;

public interface IUserService {

    // Auth
    AuthResponse register(RegisterDTO registerDTO);
    AuthResponse login(LoginDTO loginDTO);

    // CRUD utilisateur
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO getUserById(Long id);
    UserResponseDTO getUserByUsername(String username);
    UserResponseDTO updateProfile(Long id, UpdateProfileDTO dto);
    void deleteUser(Long id);
    UserResponseDTO updateUserRole(Long id, UserRole role);
}
