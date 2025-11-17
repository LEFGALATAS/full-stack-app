package com.qualco.CaseStudy.bean;

import com.qualco.CaseStudy.dto.ContinentDTO;
import com.qualco.CaseStudy.entity.Continent;
import com.qualco.CaseStudy.repository.ContinentRepository;
import com.qualco.CaseStudy.service.ContinentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContinentServiceBean implements ContinentService {

    private final ContinentRepository continentRepository;

    public ContinentServiceBean(ContinentRepository continentRepository) {
        this.continentRepository = continentRepository;
    }

    @Override
    public List<ContinentDTO> getAllContinents() {
        return continentRepository.findAll()
                .stream()
                .map(continent -> new ContinentDTO(continent.getId(), continent.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public ContinentDTO getContinentById(Integer id) {
        return continentRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Continent not found"));
    }

    @Override
    public ContinentDTO createContinent(ContinentDTO continentDTO) {
        Continent continent = new Continent();
        continent.setName(continentDTO.getName());
        return mapToDTO(continentRepository.save(continent));
    }

    @Override
    public ContinentDTO updateContinent(Integer id, ContinentDTO continentDTO) {
        Continent continent = continentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Continent not found"));
        continent.setName(continentDTO.getName());
        return mapToDTO(continentRepository.save(continent));
    }

    @Override
    public void deleteContinent(Integer id) {
        continentRepository.deleteById(id);
    }

    private ContinentDTO mapToDTO(Continent continent) {
        ContinentDTO dto = new ContinentDTO();
        dto.setId(continent.getId());
        dto.setName(continent.getName());
        return dto;
    }
}

