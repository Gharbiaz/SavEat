package tn.sesame.saveat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.sesame.saveat.DTO.AuthResponse;
import tn.sesame.saveat.DTO.LoginDTO;
import tn.sesame.saveat.DTO.RegisterDTO;
import tn.sesame.saveat.entity.UserRole;
import tn.sesame.saveat.services.IUserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IUserService userService;

    // ================= SIGNUP CUSTOMER =================
    @PostMapping("/signup/customer")
    public ResponseEntity<AuthResponse> signupCustomer(@Valid @RequestBody RegisterDTO registerDTO) {
        registerDTO.setRole(UserRole.CUSTOMER); // forcer rôle CUSTOMER
        return ResponseEntity.ok(userService.register(registerDTO));
    }

    // ================= SIGNUP STORE OWNER =================
    @PostMapping("/signup/store")
    public ResponseEntity<AuthResponse> signupStore(@Valid @RequestBody RegisterDTO registerDTO) {
        registerDTO.setRole(UserRole.STORE_OWNER); // forcer rôle STORE_OWNER
        return ResponseEntity.ok(userService.register(registerDTO));
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginDTO loginDTO) {
        return ResponseEntity.ok(userService.login(loginDTO));
    }
}
