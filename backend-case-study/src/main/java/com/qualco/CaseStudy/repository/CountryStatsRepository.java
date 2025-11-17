package com.qualco.CaseStudy.repository;

import com.qualco.CaseStudy.entity.CountryStats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CountryStatsRepository extends JpaRepository<CountryStats, Integer> {
    @Query(value = "SELECT c.country_id, c.name, c.country_code3, cs.year, cs.population, cs.gdp " +
            "FROM countries c " +
            "INNER JOIN country_stats cs ON c.country_id = cs.country_id " +
            "WHERE (cs.gdp / cs.population) = ( " +
            "    SELECT (cs2.gdp / cs2.population) " +
            "    FROM country_stats cs2 " +
            "    WHERE cs2.country_id = c.country_id " +
            "    ORDER BY (cs2.gdp / cs2.population) DESC " +
            "    LIMIT 1 " +
            ")",
            nativeQuery = true)
    List<Object[]> getMaxGdpPerCapitaPerCountry();

    @Query(
            value = "SELECT " +
                    "  cont.name AS continent_name, " +
                    "  reg.name AS region_name, " +
                    "  c.name AS country_name, " +
                    "  cs.year, " +
                    "  cs.population, " +
                    "  cs.gdp " +
                    "FROM country_stats cs " +
                    "JOIN countries c ON cs.country_id = c.country_id " +
                    "JOIN regions reg ON c.region_id = reg.region_id " +
                    "JOIN continents cont ON reg.continent_id = cont.continent_id " +
                    "WHERE (:regionId IS NULL OR reg.region_id = :regionId) " +
                    "  AND (:yearFrom IS NULL OR cs.year >= :yearFrom) " +
                    "  AND (:yearTo IS NULL OR cs.year <= :yearTo) " +
                    "ORDER BY cs.year DESC " +
                    "LIMIT :limit OFFSET :offset",
            nativeQuery = true
    )
    List<Object[]> findCountryStats(@Param("regionId") Integer regionId,
                                    @Param("yearFrom") Integer yearFrom,
                                    @Param("yearTo") Integer yearTo,
                                    @Param("limit") Integer limit,
                                    @Param("offset") Integer offset
    );
}
