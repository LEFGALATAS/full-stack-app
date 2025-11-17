package com.qualco.CaseStudy.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "region_areas")
public class RegionArea {

    @Id
    @Column(name = "region_name")
    private String regionName;

    @Column(name = "region_area")
    private BigDecimal area;

}