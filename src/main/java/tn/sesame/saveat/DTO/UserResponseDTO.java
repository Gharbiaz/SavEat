package tn.sesame.saveat.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import tn.sesame.saveat.entity.UserRole;

@Getter
@AllArgsConstructor
public class UserResponseDTO {

    private Long id;
    private String name;
    private String email;
    private UserRole role;
}
