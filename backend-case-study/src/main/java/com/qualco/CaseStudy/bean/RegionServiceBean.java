package com.qualco.CaseStudy.bean;

import com.qualco.CaseStudy.dto.ContinentRef;
import com.qualco.CaseStudy.dto.RegionDTO;
import com.qualco.CaseStudy.entity.Region;
import com.qualco.CaseStudy.repository.ContinentRepository;
import com.qualco.CaseStudy.repository.RegionRepository;
import com.qualco.CaseStudy.service.RegionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RegionServiceBean  implements RegionService {

    private final RegionRepository regionRepository;
    private final ContinentRepository continentRepository;

    public RegionServiceBean(RegionRepository regionRepository, ContinentRepository continentRepository) {
        this.regionRepository = regionRepository;
        this.continentRepository = continentRepository;
    }

    @Override
    public List<RegionDTO> getAllRegions() {
        return regionRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RegionDTO getRegionById(Integer id) {
        return regionRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Region not found"));
    }

    @Override
    public RegionDTO createRegion(RegionDTO regionDTO) {
        Region region = new Region();
        region.setName(regionDTO.getName());
        region.setContinent(continentRepository.findById(regionDTO.getContinent().getId())
                .orElseThrow(() -> new RuntimeException("Continent not found")));
        return mapToDTO(regionRepository.save(region));
    }

    @Override
    public RegionDTO updateRegion(Integer id, RegionDTO regionDTO) {
        Region region = regionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Region not found"));
        region.setName(regionDTO.getName());
        region.setContinent(continentRepository.findById(regionDTO.getContinent().getId())
                .orElseThrow(() -> new RuntimeException("Continent not found")));
        return mapToDTO(regionRepository.save(region));
    }

    @Override
    public void deleteRegion(Integer id) {
        regionRepository.deleteById(id);
    }

    private RegionDTO mapToDTO(Region region) {
        RegionDTO dto = new RegionDTO();
        dto.setId(region.getId());
        dto.setName(region.getName());

        ContinentRef continentRef = new ContinentRef();
        continentRef.setId(region.getContinent().getId());
        continentRef.setName(region.getContinent().getName());
        dto.setContinent(continentRef);

        return dto;
    }
}
