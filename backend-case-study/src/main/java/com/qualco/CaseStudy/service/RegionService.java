package com.qualco.CaseStudy.service;

import com.qualco.CaseStudy.dto.RegionDTO;

import java.util.List;

public interface RegionService {
    List<RegionDTO> getAllRegions();
    RegionDTO getRegionById(Integer id);
    RegionDTO createRegion(RegionDTO regionDTO);
    RegionDTO updateRegion(Integer id, RegionDTO regionDTO);
    void deleteRegion(Integer id);
}
