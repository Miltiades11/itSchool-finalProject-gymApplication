package com.itSchool.finalSpringProject.entity;

import com.itSchool.finalSpringProject.enums.MembershipType;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "memberships")
public class Membership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private MembershipType type;

    private LocalDate startDate;
    private LocalDate endDate;

    public Membership() {

    }

    public Membership(MembershipType type, LocalDate startDate) {
        this.type = type;
        this.startDate = startDate;
        this.endDate = scenarioEndDate(type, startDate);
    }

    private LocalDate scenarioEndDate(MembershipType type, LocalDate startDate){
        return switch (type){
            case yearly -> startDate.plusYears(1);
            case monthly -> startDate.plusMonths(1);
        };
    }

    public boolean isActive() {
        return LocalDate.now().isBefore(endDate.plusDays(1));
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MembershipType getType() {
        return type;
    }

    public void setType(MembershipType type) {
        this.type = type;
        this.endDate = scenarioEndDate(type, this.startDate);
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
        this.endDate = scenarioEndDate(this.type, startDate);
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
