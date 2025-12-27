package tn.sesame.saveat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.sesame.saveat.DTO.AuthResponse;
import tn.sesame.saveat.DTO.LoginDTO;
import tn.sesame.saveat.DTO.RegisterDTO;
import tn.sesame.saveat.services.IUserService;

import jakarta.validation.Valid;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Saveat/auth")
public class AuthController {

    private final IUserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody RegisterDTO registerDTO) {
        AuthResponse response = userService.register(registerDTO);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginDTO loginDTO) {
        AuthResponse response = userService.login(loginDTO);
        return ResponseEntity.ok(response);
    }
}
