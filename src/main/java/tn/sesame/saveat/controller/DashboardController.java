package tn.sesame.saveat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.sesame.saveat.DTO.DashboardDTO;
import tn.sesame.saveat.repository.GoodDealRepository;
import tn.sesame.saveat.repository.ProductRequestRepository;
import tn.sesame.saveat.repository.StoreRepository;
import tn.sesame.saveat.repository.UserRepository;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final GoodDealRepository goodDealRepository;
    private final ProductRequestRepository productRequestRepository;

    @GetMapping("/stats")
    public ResponseEntity<DashboardDTO> getStats() {
        // Only Admin should access this (SecurityConfig should handle it, or we add
        // check here)
        // For now, returning simple counts
        long users = userRepository.count();
        long stores = storeRepository.count();
        long deals = goodDealRepository.count();
        long requests = productRequestRepository.count();

        return ResponseEntity.ok(new DashboardDTO(users, stores, deals, requests));
    }
}
