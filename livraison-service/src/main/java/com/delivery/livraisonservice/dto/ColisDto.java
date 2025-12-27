package com.delivery.livraisonservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ColisDto {
    private Long id;
    private String reference;
    private String destinataire;
    private String statut;
    private double latitude;
    private double longitude;
}
