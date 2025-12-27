package com.delivery.adminservice.dtos;

import lombok.Data;

@Data
public class ColisDTO {
    private Long id;
    private String reference;     // ex : COLIS-2024-001
    private String destinataire;  // Nom du client
    private String statut;        // En préparation / En route / Livré
    private Double latitude;      // position actuelle
    private Double longitude;     // position actuelle
}
