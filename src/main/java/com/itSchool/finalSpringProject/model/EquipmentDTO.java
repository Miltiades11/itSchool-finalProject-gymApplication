package com.itSchool.finalSpringProject.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class EquipmentDTO {

    private Long id;

    private String name;
    private String type;
    private String brand;

    private LocalDate lastMaintenance;
    private LocalDate nextMaintenance;

    private Set<Long> gymClassIds = new HashSet<>();

    public EquipmentDTO() {

    }

    public EquipmentDTO(Long id, String name, String type, String brand,
                        LocalDate lastMaintenance, LocalDate nextMaintenance) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.brand = brand;
        this.lastMaintenance = lastMaintenance;
        this.nextMaintenance = nextMaintenance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public LocalDate getLastMaintenance() {
        return lastMaintenance;
    }

    public void setLastMaintenance(LocalDate lastMaintenance) {
        this.lastMaintenance = lastMaintenance;
    }

    public LocalDate getNextMaintenance() {
        return nextMaintenance;
    }

    public void setNextMaintenance(LocalDate nextMaintenance) {
        this.nextMaintenance = nextMaintenance;
    }

    public Set<Long> getGymClassIds() {
        return gymClassIds;
    }

    public void setGymClassIds(Set<Long> gymClassIds) {
        this.gymClassIds = gymClassIds;
    }
}
