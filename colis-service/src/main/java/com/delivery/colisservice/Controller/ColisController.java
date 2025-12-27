package com.delivery.colisservice.Controller;

import com.delivery.colisservice.Entities.Colis;
import com.delivery.colisservice.Services.ColisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colis")
@RequiredArgsConstructor
public class ColisController {

    private final ColisService colisService;

    @GetMapping
    public List<Colis> getAll() {
        return colisService.getAll();
    }

    @GetMapping("/{id}")
    public Colis getById(@PathVariable Long id) {
        return colisService.getById(id);
    }

    @PostMapping
    public Colis create(@RequestBody Colis colis) {
        return colisService.create(colis);
    }

    @PutMapping("/{id}")
    public Colis update(@PathVariable Long id, @RequestBody Colis colis) {
        return colisService.update(id, colis);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        colisService.delete(id);
    }
}
