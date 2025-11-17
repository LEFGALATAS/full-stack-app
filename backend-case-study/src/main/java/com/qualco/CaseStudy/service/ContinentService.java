package com.qualco.CaseStudy.service;

import com.qualco.CaseStudy.dto.ContinentDTO;

import java.util.List;

public interface ContinentService {
    List<ContinentDTO> getAllContinents();
    ContinentDTO getContinentById(Integer id);
    ContinentDTO createContinent(ContinentDTO continentDTO);
    ContinentDTO updateContinent(Integer id, ContinentDTO continentDTO);
    void deleteContinent(Integer id);


}
