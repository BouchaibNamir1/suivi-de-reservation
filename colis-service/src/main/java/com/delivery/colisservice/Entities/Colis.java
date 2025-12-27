package com.delivery.colisservice.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Colis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;     // ex : COLIS-2024-001
    private String destinataire;  // Nom du client
    private String statut;        // En préparation / En route / Livré
    private double latitude;      // position actuelle
    private double longitude;     // position actuelle
}
