package com.qualco.CaseStudy.repository;

import com.qualco.CaseStudy.entity.CountryLanguage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CountryLanguagesRepository extends JpaRepository<CountryLanguage, Integer> {

    @Query(value = "SELECT l.language FROM country_languages cl " +
            "JOIN languages l ON cl.language_id = l.language_id " +
            "WHERE cl.country_id = :countryId", nativeQuery = true)
    List<String> findLanguageNamesByCountryId(@Param("countryId") Integer countryId);
}
