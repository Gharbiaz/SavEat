package tn.sesame.saveat.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;
import tn.sesame.saveat.entity.UserRole;

@Data
public class RegisterDTO {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must contain between 2 and 50 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must contain at least 8 characters")
    // Password must contain uppercase, lowercase, number
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$",
            message = "Password must contain a lowercase letter, an uppercase letter, and a number"
    )
    private String password;

    @NotNull(message = "Role is required")
    private UserRole role;

    @Pattern(
            regexp = "^[0-9]{8}$",
            message = "Phone number must be exactly 8 digits"
    )
    private String phone;

    @Size(max = 150, message = "Address must not exceed 150 characters")
    private String address;
}
