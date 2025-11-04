package com.ra.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "BuildingDB")
public class BuildingDB {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "building_name", length = 100,nullable = false)
    private String buildingName;
    @Column(name = "building_area", nullable = false)
    private double buildingArea;
    @Column(name = "area_unit", nullable = false, length = 10)
    private String areaUnit;
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;
    @Column(name = "time", length = 10,nullable = false)
    private int time;
    @Column(name = "time_unit", length = 10,nullable = false)
    private String timeUnit;
    @Column(name = "design", nullable = false)
    private String design;
    @Column(name = "content",nullable = false)
    private String content;
    @Column(name = "status", columnDefinition = "tinyint default 1")
    private int status;
}
