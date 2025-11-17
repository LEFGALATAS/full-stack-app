package com.qualco.CaseStudy.controller;

import com.qualco.CaseStudy.dto.ContinentDTO;
import com.qualco.CaseStudy.service.ContinentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/continents")
public class ContinentController {

    private final ContinentService continentService;

    public ContinentController(ContinentService continentService) {
        this.continentService = continentService;
    }

    @GetMapping
    public List<ContinentDTO> getAllContinents() {
        return continentService.getAllContinents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContinentDTO> getContinentById(@PathVariable Integer id) {
        return ResponseEntity.ok(continentService.getContinentById(id));
    }

    @PostMapping
    public ResponseEntity<ContinentDTO> createContinent(@RequestBody ContinentDTO continentDTO) {
        return ResponseEntity.ok(continentService.createContinent(continentDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContinentDTO> updateContinent(@PathVariable Integer id,
                                                        @RequestBody ContinentDTO continentDTO) {
        return ResponseEntity.ok(continentService.updateContinent(id, continentDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContinent(@PathVariable Integer id) {
        continentService.deleteContinent(id);
        return ResponseEntity.noContent().build();
    }
}
