package com.qualco.CaseStudy.bean;

import com.qualco.CaseStudy.dto.ContinentsRegionDTO;
import com.qualco.CaseStudy.dto.CountryStatsDto;
import com.qualco.CaseStudy.repository.CountryStatsRepository;
import com.qualco.CaseStudy.service.CountryStatsService;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CountryStatsServiceBean implements CountryStatsService {

    private final CountryStatsRepository countryStatsRepository;

    public CountryStatsServiceBean(CountryStatsRepository countryStatsRepository) {
        this.countryStatsRepository = countryStatsRepository;
    }

    public List<CountryStatsDto> getMaxGdpPerCapitaPerCountry() {
        List<Object[]> results = countryStatsRepository.getMaxGdpPerCapitaPerCountry();

        return results.stream().map(row -> new CountryStatsDto(
                ((Number) row[0]).longValue(),
                (String) row[1],
                (String) row[2],
                ((Number) row[3]).intValue(),
                ((Number) row[4]).longValue(),
                ((Number) row[5]).longValue()
        )).toList();
    }

}
