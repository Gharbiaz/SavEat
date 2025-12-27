package tn.sesame.saveat.DTO;
import lombok.Data;
import java.util.Date;
import tn.sesame.saveat.entity.RatingType;

@Data
public class RatingDTOs {
    private Long ratingId;
    private Integer score;
    private String comment;
    private Date timestamp;
    private Long userId;
    private Long storeId;
    private Long productId;
    private Long goodDealId;
    private RatingType ratingType;
}
