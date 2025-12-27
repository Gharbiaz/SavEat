package tn.sesame.saveat.DTO;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class LoginDTO {
    @NotBlank
    private String email;
    @NotBlank
    private String password;
}
