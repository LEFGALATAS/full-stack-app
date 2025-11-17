package com.qualco.CaseStudy.entity;


import java.io.Serializable;
import java.util.Objects;

public class CountryStatsId implements Serializable {
    private Integer countryId;
    private Integer year;

    @Override
    public int hashCode() { return Objects.hash(countryId, year); }
    @Override
    public boolean equals(Object o) { return o instanceof CountryStatsId cs &&
            cs.countryId.equals(countryId) && cs.year.equals(year); }
}