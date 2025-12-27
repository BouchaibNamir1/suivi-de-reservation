package com.delivery.livraisonservice.service;

import com.delivery.livraisonservice.client.ColisClient;
import com.delivery.livraisonservice.dto.ColisDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivraisonService {

    private final ColisClient colisClient;

    public List<ColisDto> getAllColis() {
        return colisClient.getAllColis();
    }

    public ColisDto getColisById(Long id) {
        return colisClient.getColisById(id);
    }

    public String getTrackingMessage(Long id) {
        ColisDto colis = colisClient.getColisById(id);
        if (colis == null) {
            return "Aucun colis trouvé pour l'id " + id;
        }
        return "Le colis " + colis.getReference()
                + " pour " + colis.getDestinataire()
                + " est actuellement : " + colis.getStatut()
                + " (lat=" + colis.getLatitude()
                + ", lon=" + colis.getLongitude() + ")";
    }
}
