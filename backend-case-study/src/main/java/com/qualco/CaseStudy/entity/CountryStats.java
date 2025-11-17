package com.qualco.CaseStudy.entity;


import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "country_stats")
@IdClass(CountryStatsId.class)
public class CountryStats {

    @Id
    @Column(name = "country_id")
    private Integer countryId;

    @Id
    @Column(name = "year")
    private Integer year;

    @Column(name = "population")
    private Integer population;

    @Column(name = "gdp")
    private BigDecimal gdp;

    @ManyToOne
    @JoinColumn(name = "country_id", insertable = false, updatable = false)
    private Country country;
}