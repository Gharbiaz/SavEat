package tn.sesame.saveat.DTO;

import lombok.Data;
import tn.sesame.saveat.entity.UserRole;
import java.util.Date;

@Data
public class UserResponseDTO {
    private Long userId;
    private String name;
    private String email;
    private UserRole role;
    private String phone;
    private String address;
    private Date createdAt;
}
