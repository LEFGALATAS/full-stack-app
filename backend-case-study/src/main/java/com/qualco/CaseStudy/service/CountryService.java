package com.qualco.CaseStudy.service;

import com.qualco.CaseStudy.dto.CountryDTO;

import java.util.List;

public interface CountryService {
    List<CountryDTO> getAllCountries();
    CountryDTO getCountryById(Integer id);
    CountryDTO createCountry(CountryDTO countryDTO);
    CountryDTO updateCountry(Integer id, CountryDTO countryDTO);
    void deleteCountry(Integer id);
    List<String> getLanguageNamesByCountryId(Integer countryId);
}
