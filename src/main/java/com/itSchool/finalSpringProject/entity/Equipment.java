package com.itSchool.finalSpringProject.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "equipments")
public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   private String name;
   private String type;
   private String brand;

   private LocalDate lastMaintenance;
   private LocalDate nextMaintenance;

    @ManyToMany(mappedBy = "equipments")
    private Set<GymClass> gymClasses = new HashSet<>();

    public Equipment() {

    }

    public Equipment(String name, String type, String brand) {
        this.name = name;
        this.type = type;
        this.brand = brand;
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

    public Set<GymClass> getGymClasses() {
        return gymClasses;
    }

    public void setGymClasses(Set<GymClass> gymClasses) {
        this.gymClasses = gymClasses;
    }
}
