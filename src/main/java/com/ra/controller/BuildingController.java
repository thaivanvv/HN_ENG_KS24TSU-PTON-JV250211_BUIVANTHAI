package com.ra.controller;

import com.ra.model.dto.request.RequestDto;
import com.ra.model.entity.BuildingDB;
import com.ra.service.BuildingDBService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/buildings")
public class BuildingController {
    @Autowired
    private BuildingDBService buildingDBService;

    @GetMapping
    public ResponseEntity<?> getAllBuildings() {
        return buildingDBService.getAllBuildings();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addBuilding(@Valid @ModelAttribute RequestDto requestDto) {
        return buildingDBService.addBuilding(requestDto);
    }

    @PutMapping("/update/building/{id}")
    public ResponseEntity<?> updateBuilding(@PathVariable int id, @Valid @ModelAttribute RequestDto requestDto) {
        return buildingDBService.update(id, requestDto);
    }

    @PatchMapping("/changeStatus/Building/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable int id) {
        return buildingDBService.changeStatus(id);
    }

    @GetMapping("/searchBuildingByName/{search}")
    public ResponseEntity<?> getBuildingsByName(@PathVariable String search) {
        return buildingDBService.searchBuildingByName(search);
    }

    @GetMapping("/searchBuildingsByStatus/{status}")
    public ResponseEntity<?> getBuildingsByStatus(@PathVariable String status) {
        return buildingDBService.searchBuildingsByStatus(status);
    }
}
