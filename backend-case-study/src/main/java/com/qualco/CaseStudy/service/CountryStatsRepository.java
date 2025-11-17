package com.qualco.CaseStudy.service;

import com.qualco.CaseStudy.dto.CountryStatsDto;

import java.util.List;

public interface CountryStatsRepository {

    List<CountryStatsDto> getMaxGdpPerCapitaPerCountry();
}
