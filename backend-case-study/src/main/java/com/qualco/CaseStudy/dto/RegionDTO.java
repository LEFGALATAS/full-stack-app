package com.qualco.CaseStudy.dto;

import lombok.Data;

@Data
public class RegionDTO {
    private Integer id;
    private String name;
    private ContinentRef continent;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ContinentRef getContinent() { return continent; }
    public void setContinent(ContinentRef continent) { this.continent = continent; }
}