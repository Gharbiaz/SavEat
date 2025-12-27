package tn.sesame.saveat.DTO;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class ResetPasswordDTO {
    @NotBlank
    private String token;
    @NotBlank
    private String newPassword;
}
