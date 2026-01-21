package com.itSchool.finalSpringProject.repository;

import com.itSchool.finalSpringProject.entity.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipmentRepository extends JpaRepository<Equipment,Long> {
}
