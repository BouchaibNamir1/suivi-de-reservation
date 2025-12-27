package com.delivery.livraisonservice.client;

import com.delivery.livraisonservice.dto.ColisDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "colis-service", url = "http://localhost:8081")
public interface ColisClient {

    @GetMapping("/api/colis")
    List<ColisDto> getAllColis();

    @GetMapping("/api/colis/{id}")
    ColisDto getColisById(@PathVariable("id") Long id);
}
