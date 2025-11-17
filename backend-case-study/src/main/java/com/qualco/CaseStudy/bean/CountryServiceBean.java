package com.qualco.CaseStudy.bean;

import com.qualco.CaseStudy.dto.CountryDTO;
import com.qualco.CaseStudy.dto.RegionRef;
import com.qualco.CaseStudy.entity.Country;
import com.qualco.CaseStudy.repository.CountryLanguagesRepository;
import com.qualco.CaseStudy.repository.CountryRepository;
import com.qualco.CaseStudy.repository.RegionRepository;
import com.qualco.CaseStudy.service.CountryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CountryServiceBean  implements CountryService {

    private final CountryRepository countryRepository;
    private final RegionRepository regionRepository;
    private final CountryLanguagesRepository countryLanguagesRepository;

    public CountryServiceBean(CountryRepository countryRepository, RegionRepository regionRepository, CountryLanguagesRepository countryLanguagesRepository) {
        this.countryRepository = countryRepository;
        this.regionRepository = regionRepository;
        this.countryLanguagesRepository = countryLanguagesRepository;
    }

    @Override
    public List<CountryDTO> getAllCountries() {
        return countryRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CountryDTO getCountryById(Integer id) {
        return countryRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Country not found"));
    }

    @Override
    public CountryDTO createCountry(CountryDTO countryDTO) {
        Country country = new Country();
        country.setName(countryDTO.getName());
        country.setCode2(countryDTO.getCode2());
        country.setCode3(countryDTO.getCode3());
        country.setArea(countryDTO.getArea());
        country.setNationalDay(countryDTO.getNationalDay());
        country.setRegion(regionRepository.findById(countryDTO.getRegion().getId())
                .orElseThrow(() -> new RuntimeException("Region not found")));
        return mapToDTO(countryRepository.save(country));
    }

    @Override
    public CountryDTO updateCountry(Integer id, CountryDTO countryDTO) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Country not found"));
        country.setName(countryDTO.getName());
        country.setCode2(countryDTO.getCode2());
        country.setCode3(countryDTO.getCode3());
        country.setArea(countryDTO.getArea());
        country.setNationalDay(countryDTO.getNationalDay());
        country.setRegion(regionRepository.findById(countryDTO.getRegion().getId())
                .orElseThrow(() -> new RuntimeException("Region not found")));
        return mapToDTO(countryRepository.save(country));
    }

    @Override
    public void deleteCountry(Integer id) {
        countryRepository.deleteById(id);
    }

    private CountryDTO mapToDTO(Country country) {
        CountryDTO dto = new CountryDTO();
        dto.setId(country.getId());
        dto.setName(country.getName());
        dto.setCode2(country.getCode2());
        dto.setCode3(country.getCode3());
        dto.setArea(country.getArea());
        dto.setNationalDay(country.getNationalDay());

        RegionRef regionRef = new RegionRef();
        regionRef.setId(country.getRegion().getId());
        regionRef.setName(country.getRegion().getName());
        dto.setRegion(regionRef);

        return dto;
    }

    public List<String> getLanguageNamesByCountryId(Integer countryId) {
        return countryLanguagesRepository.findLanguageNamesByCountryId(countryId);
    }
}
