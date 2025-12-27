package com.delivery.adminservice.services;

import com.delivery.adminservice.clients.ColisFeignClient;
import com.delivery.adminservice.dtos.ColisDTO;
import com.delivery.adminservice.dtos.StatsDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final ColisFeignClient colisFeignClient;

    public List<ColisDTO> getAllColis() {
        return colisFeignClient.getAllColis();
    }

    public StatsDTO getStats() {
        List<ColisDTO> colis = colisFeignClient.getAllColis();
        long total = colis.size();

        return StatsDTO.builder()
                .totalColis(total)
                .colisRestants(total)
                .build();
    }
}
