package com.qualco.CaseStudy.dto;

import lombok.Data;

import java.util.List;

@Data
public class CountryLanguageDTO {

    private Integer countryId;
    private List<String> languages;

    public CountryLanguageDTO(Integer countryId, List<String> languages) {
        this.countryId = countryId;
        this.languages = languages;
    }

    public Integer getCountryId() {
        return countryId;
    }

    public List<String> getLanguages() {
        return languages;
    }
}
