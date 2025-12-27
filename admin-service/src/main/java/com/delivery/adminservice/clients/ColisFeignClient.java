package com.delivery.adminservice.clients;

import com.delivery.adminservice.dtos.ColisDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(
        name = "colis-service",
        url = "${colis.service.url}"
)
public interface ColisFeignClient {

    @GetMapping("/api/colis")
    List<ColisDTO> getAllColis();
}
