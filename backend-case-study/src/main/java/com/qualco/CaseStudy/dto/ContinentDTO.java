package com.qualco.CaseStudy.dto;

import lombok.Data;

@Data
public class ContinentDTO {
    private Integer id;
    private String name;

    public ContinentDTO() {}

    public ContinentDTO(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}