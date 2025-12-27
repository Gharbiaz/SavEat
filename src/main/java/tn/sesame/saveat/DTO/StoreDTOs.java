package tn.sesame.saveat.DTO;

import lombok.Data;

@Data
public class StoreDTOs {
    private Long storeId;
    private String name;
    private String location;
    private String category;
    private Long ownerId;
}
