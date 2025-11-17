package com.qualco.CaseStudy.controller;

import com.qualco.CaseStudy.dto.ContinentsRegionDTO;
import com.qualco.CaseStudy.dto.CountryDTO;
import com.qualco.CaseStudy.dto.CountryLanguageDTO;
import com.qualco.CaseStudy.dto.CountryStatsDto;
import com.qualco.CaseStudy.service.CountryService;
import com.qualco.CaseStudy.service.CountryStatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryService countryService;
    private final CountryStatsService countryStatsService;

    public CountryController(CountryService countryService, CountryStatsService countryStatsService) {
        this.countryService = countryService;
        this.countryStatsService = countryStatsService;
    }

    @GetMapping
    public List<CountryDTO> getAllCountries() {
        return countryService.getAllCountries();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CountryDTO> getCountryById(@PathVariable Integer id) {
        return ResponseEntity.ok(countryService.getCountryById(id));
    }

    @PostMapping
    public ResponseEntity<CountryDTO> createCountry(@RequestBody CountryDTO countryDTO) {
        return ResponseEntity.ok(countryService.createCountry(countryDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CountryDTO> updateCountry(@PathVariable Integer id,
                                                    @RequestBody CountryDTO countryDTO) {
        return ResponseEntity.ok(countryService.updateCountry(id, countryDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCountry(@PathVariable Integer id) {
        countryService.deleteCountry(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{countryId}/languages")
    public CountryLanguageDTO getLanguagesByCountry(@PathVariable Integer countryId) {
        List<String> languages = countryService.getLanguageNamesByCountryId(countryId);
        return new CountryLanguageDTO(countryId, languages);
    }

    @GetMapping("/max-gdp-per-capita")
    public List<CountryStatsDto> getMaxGdpPerCapita() {
        return countryStatsService.getMaxGdpPerCapitaPerCountry();
    }

}
