package tn.sesame.saveat.DTO;

import lombok.Data;
import java.util.Date;

@Data
public class CommentDTOs {
    private Long commentId;
    private String content;
    private Date timestamp;
    private Long userId;
    private Long goodDealId;
}
