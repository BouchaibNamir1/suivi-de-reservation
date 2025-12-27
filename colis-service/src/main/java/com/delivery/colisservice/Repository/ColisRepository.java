package com.delivery.colisservice.Repository;

import com.delivery.colisservice.Entities.Colis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColisRepository extends JpaRepository<Colis, Long> {
}
