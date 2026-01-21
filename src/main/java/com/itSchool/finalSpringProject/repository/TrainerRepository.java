package com.itSchool.finalSpringProject.repository;

import com.itSchool.finalSpringProject.entity.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainerRepository extends JpaRepository<Trainer,Long> {
}
