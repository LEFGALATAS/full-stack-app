package com.qualco.CaseStudy.service;
import com.qualco.CaseStudy.dto.LanguageDTO;

import java.util.List;

public interface LanguageService {
    List<LanguageDTO> getAllLanguages();
    LanguageDTO getLanguageById(Integer id);
    LanguageDTO createLanguage(LanguageDTO languageDTO);
    LanguageDTO updateLanguage(Integer id, LanguageDTO languageDTO);
    void deleteLanguage(Integer id);
}
