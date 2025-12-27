package tn.sesame.saveat.DTO;

import lombok.Data;
import java.util.Date;

@Data
public class ProductDTOs {
    private Long productId;
    private String name;
    private String category;
    private Date expirationDate;
    private Double originalPrice;
    private Double discountedPrice;
    private Integer quantity;
    private Long storeId;
}
