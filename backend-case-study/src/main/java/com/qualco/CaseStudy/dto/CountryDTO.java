package com.qualco.CaseStudy.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CountryDTO {
    private Integer id;
    private String name;
    private BigDecimal area;
    private LocalDate nationalDay;
    private String code2;
    private String code3;
    private RegionRef region;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getArea() { return area; }
    public void setArea(BigDecimal area) { this.area = area; }

    public LocalDate getNationalDay() { return nationalDay; }
    public void setNationalDay(LocalDate nationalDay) { this.nationalDay = nationalDay; }

    public String getCode2() { return code2; }
    public void setCode2(String code2) { this.code2 = code2; }

    public String getCode3() { return code3; }
    public void setCode3(String code3) { this.code3 = code3; }

    public RegionRef getRegion() { return region; }
    public void setRegion(RegionRef region) { this.region = region; }
}
