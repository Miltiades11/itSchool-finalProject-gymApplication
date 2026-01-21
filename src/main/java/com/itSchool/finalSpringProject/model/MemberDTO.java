package com.itSchool.finalSpringProject.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class MemberDTO {
    private Long id;
    private String cnp;
    private String fullName;
    private Integer age;
    private String email;
    private String phoneNumber;
    private LocalDate registrationDate;
    private MembershipDTO membership;

    private Set<Long> gymClassIds = new HashSet<>();

    public MemberDTO() {

    }

    public MemberDTO(Long id, String cnp, String fullName, Integer age,
                     String email, String phoneNumber, LocalDate registrationDate, MembershipDTO membership) {
        this.id = id;
        this.cnp = cnp;
        this.fullName = fullName;
        this.age = age;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.registrationDate = registrationDate;
        this.membership = membership;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCnp() {
        return cnp;
    }

    public void setCnp(String cnp) {
        this.cnp = cnp;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public MembershipDTO getMembership() {
        return membership;
    }

    public void setMembership(MembershipDTO membership) {
        this.membership = membership;
    }

    public Set<Long> getGymClassIds() {
        return gymClassIds;
    }

    public void setGymClassIds(Set<Long> gymClassIds) {
        this.gymClassIds = gymClassIds;
    }
}
