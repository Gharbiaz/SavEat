package tn.sesame.saveat.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardDTO {
    private long totalUsers;
    private long totalStores;
    private long totalGoodDeals;
    private long activeRequests;
}
