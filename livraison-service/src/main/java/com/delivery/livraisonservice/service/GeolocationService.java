package com.delivery.livraisonservice.service;

import com.delivery.livraisonservice.client.ColisClient;
import com.delivery.livraisonservice.dto.ColisDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class GeolocationService {

    private final WebClient webClient;
    private final ColisClient colisClient;

    public String getAddressForColis(Long id) {
        ColisDto colis = colisClient.getColisById(id);

        if (colis == null) {
            return "Aucun colis trouvé pour cet ID " + id;
        }

        // 1) Appel à l'API OpenStreetMap (comme avant)
        String json = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/reverse")
                        .queryParam("format", "jsonv2")
                        .queryParam("lat", colis.getLatitude())
                        .queryParam("lon", colis.getLongitude())
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .block();

        // 2) Extraction très simple du champ "display_name" dans le JSON
        String displayName = "adresse inconnue";
        if (json != null) {
            String key = "\"display_name\":\"";
            int index = json.indexOf(key);
            if (index != -1) {
                int start = index + key.length();
                int end = json.indexOf("\"", start);
                if (end != -1) {
                    displayName = json.substring(start, end);
                }
            }
        }

        // 3) Message joli
        return "Le colis " + colis.getReference() +
                " destiné à " + colis.getDestinataire() +
                " est actuellement localisé à : " + displayName + ".";
    }
}


