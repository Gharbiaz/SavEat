package tn.sesame.saveat.DTO;

import lombok.Data;
import java.util.Date;

@Data
public class ProductRequestDTOs {
    private Long requestId;
    private Long userId;
    private Long productId;
    private Integer quantity;
    private Date requestDate;
    private String status;
}
