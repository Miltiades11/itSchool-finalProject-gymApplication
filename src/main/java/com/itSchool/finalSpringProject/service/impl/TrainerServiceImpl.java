package com.itSchool.finalSpringProject.service.impl;

import com.itSchool.finalSpringProject.entity.Trainer;
import com.itSchool.finalSpringProject.model.TrainerDTO;
import com.itSchool.finalSpringProject.repository.TrainerRepository;
import com.itSchool.finalSpringProject.service.TrainerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrainerServiceImpl implements TrainerService {

    private TrainerRepository trainerRepository;

    @Autowired
    public TrainerServiceImpl(TrainerRepository trainerRepository) {
        this.trainerRepository = trainerRepository;
    }

    @Override
    public TrainerDTO getTrainerById(Long id) {
        Trainer trainer = trainerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trainer not found by " + id));
        return convertToTrainerDTO(trainer);
    }

    @Override
    public List<TrainerDTO> getAllTrainers() {

        return trainerRepository.findAll().stream()
                .map(trainer -> convertToTrainerDTO(trainer))
                .collect(Collectors.toList());
    }

    @Override
    public TrainerDTO addTrainer(TrainerDTO trainerDTO) {
        Trainer trainer = trainerRepository.save(convertToTrainer(trainerDTO));
        return convertToTrainerDTO(trainer);
    }

    @Override
    public TrainerDTO updateTrainer(TrainerDTO trainerDTO) {        //PUT
        Trainer trainerToUpdate = trainerRepository.findById(trainerDTO.getId())
                .orElseThrow(() -> new RuntimeException("Trainer not found by " + trainerDTO.getId()));
        trainerToUpdate.setFullName(trainerDTO.getFullName());
        trainerToUpdate.setAge(trainerDTO.getAge());
        trainerToUpdate.setEmail(trainerDTO.getEmail());
        trainerToUpdate.setPhoneNumber(trainerDTO.getPhoneNumber());
        trainerToUpdate.setSpecialization(trainerDTO.getSpecialization());
        trainerToUpdate.setHireDate(trainerDTO.getHireDate());

        Trainer updatedTrainer = trainerRepository.save(trainerToUpdate);
        return convertToTrainerDTO(updatedTrainer);
    }

    @Override
    public void deleteTrainer(Long id) {
        if(trainerRepository.existsById(id)){
            trainerRepository.deleteById(id);
        } else{
            throw new RuntimeException("Trainer not found by " + id);
        }
    }

    //=================================UTILS=======================================

    private TrainerDTO convertToTrainerDTO(Trainer trainer){

        return new TrainerDTO(trainer.getId(), trainer.getFullName(), trainer.getAge(),
                trainer.getEmail(), trainer.getPhoneNumber(), trainer.getSpecialization(),
                trainer.getHireDate());
    }

    private Trainer convertToTrainer(TrainerDTO trainerDTO){

        return new Trainer(trainerDTO.getFullName(), trainerDTO.getAge(),
                trainerDTO.getEmail(), trainerDTO.getPhoneNumber(), trainerDTO.getSpecialization(),
                trainerDTO.getHireDate());
    }
}
