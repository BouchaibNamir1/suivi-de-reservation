package com.delivery.livraisonservice.controller;

import com.delivery.livraisonservice.service.GeolocationService;
import com.delivery.livraisonservice.service.LivraisonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/livraisons")
@RequiredArgsConstructor
public class LivraisonController {

    private final LivraisonService livraisonService;
    private final GeolocationService geolocationService;

    // ---------------- TRACKING NORMAL ----------------
    @GetMapping("/{id}")
    public String getTrackingMessage(@PathVariable Long id) {
        return livraisonService.getTrackingMessage(id);
    }

    // ---------------- NOUVEL ENDPOINT GEOLOCALISATION ----------------
    @GetMapping("/geoloc/{id}")
    public String getGeolocation(@PathVariable Long id) {
        return geolocationService.getAddressForColis(id);
    }
}
