package com.qualco.CaseStudy.bean;

import com.qualco.CaseStudy.dto.LanguageDTO;
import com.qualco.CaseStudy.entity.Language;
import com.qualco.CaseStudy.repository.LanguageRepository;
import com.qualco.CaseStudy.service.LanguageService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LanguageServiceBean implements LanguageService {

    private final LanguageRepository languageRepository;

    public LanguageServiceBean(LanguageRepository languageRepository) {
        this.languageRepository = languageRepository;
    }

    @Override
    public List<LanguageDTO> getAllLanguages() {
        return languageRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LanguageDTO getLanguageById(Integer id) {
        return languageRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Language not found"));
    }

    @Override
    public LanguageDTO createLanguage(LanguageDTO languageDTO) {
        Language language = new Language();
        language.setLanguage(languageDTO.getLanguage());
        return mapToDTO(languageRepository.save(language));
    }

    @Override
    public LanguageDTO updateLanguage(Integer id, LanguageDTO languageDTO) {
        Language language = languageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Language not found"));
        language.setLanguage(languageDTO.getLanguage());
        return mapToDTO(languageRepository.save(language));
    }

    @Override
    public void deleteLanguage(Integer id) {
        languageRepository.deleteById(id);
    }

    private LanguageDTO mapToDTO(Language language) {
        LanguageDTO dto = new LanguageDTO();
        dto.setId(language.getId());
        dto.setLanguage(language.getLanguage());
        return dto;
    }
}

