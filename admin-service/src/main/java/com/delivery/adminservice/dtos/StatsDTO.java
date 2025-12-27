package com.delivery.adminservice.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StatsDTO {
    private long totalColis;
    private long colisRestants;
}
