package com.itSchool.finalSpringProject.service;

import com.itSchool.finalSpringProject.model.TrainerDTO;

import java.util.List;

public interface TrainerService {

    TrainerDTO getTrainerById(Long id);

    List<TrainerDTO> getAllTrainers();

    TrainerDTO addTrainer(TrainerDTO trainerDTO);

    TrainerDTO updateTrainer(TrainerDTO trainerDTO); // PUT

    void deleteTrainer(Long id);
}
