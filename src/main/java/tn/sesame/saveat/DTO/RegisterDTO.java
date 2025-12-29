package tn.sesame.saveat.DTO;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class RegisterDTO {
    @NotBlank
    private String name;

    @NotBlank
    private String email;

    @NotBlank
    private String password;

    private String phone;
    private String address;

    private tn.sesame.saveat.entity.UserRole role;
}       