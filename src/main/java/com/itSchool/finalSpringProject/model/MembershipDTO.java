package com.itSchool.finalSpringProject.model;

import com.itSchool.finalSpringProject.enums.MembershipType;

import java.time.LocalDate;

public class MembershipDTO {
    private Long id;
    private MembershipType type;
    private LocalDate startDate;
    private LocalDate endDate;

    public MembershipDTO() {

    }

    public MembershipDTO(Long id, MembershipType type, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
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
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
