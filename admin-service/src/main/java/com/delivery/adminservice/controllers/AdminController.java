package com.delivery.adminservice.controllers;

import com.delivery.adminservice.dtos.ColisDTO;
import com.delivery.adminservice.dtos.StatsDTO;
import com.delivery.adminservice.services.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/colis")
    public List<ColisDTO> getAllColis() {
        return adminService.getAllColis();
    }

    @GetMapping("/stats")
    public StatsDTO getStats() {
        return adminService.getStats();
    }

}
