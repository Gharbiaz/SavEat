package tn.sesame.saveat.DTO;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class ChangePasswordDTO {
    @NotBlank
    private String currentPassword;
    @NotBlank
    private String newPassword;
}
