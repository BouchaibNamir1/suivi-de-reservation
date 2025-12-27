package com.delivery.colisservice.Services;

import com.delivery.colisservice.Entities.Colis;

import java.util.List;

public interface ColisService {

    List<Colis> getAll();
    Colis getById(Long id);
    Colis create(Colis colis);
    Colis update(Long id, Colis colis);
    void delete(Long id);
}
