package tn.sesame.saveat.DTO;

import lombok.Data;
import java.util.Date;

@Data
public class GoodDealDTOs {
    private Long goodDealId;
    private String title;
    private String description;
    private String imageUrl;
    private Date createdAt;
    private String location;
    private Double latitude;
    private Double longitude;
    private Long userId;
}
