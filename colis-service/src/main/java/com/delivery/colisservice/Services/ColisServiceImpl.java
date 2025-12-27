package com.delivery.colisservice.Services;

import com.delivery.colisservice.Entities.Colis;
import com.delivery.colisservice.Repository.ColisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ColisServiceImpl implements ColisService {

    private final ColisRepository colisRepository;

    @Override
    public List<Colis> getAll() {
        return colisRepository.findAll();
    }

    @Override
    public Colis getById(Long id) {
        return colisRepository.findById(id).orElse(null);
    }

    @Override
    public Colis create(Colis colis) {
        return colisRepository.save(colis);
    }

    @Override
    public Colis update(Long id, Colis colis) {
        Colis existing = colisRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setReference(colis.getReference());
        existing.setDestinataire(colis.getDestinataire());
        existing.setStatut(colis.getStatut());
        existing.setLatitude(colis.getLatitude());
        existing.setLongitude(colis.getLongitude());

        return colisRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        colisRepository.deleteById(id);
    }
}
