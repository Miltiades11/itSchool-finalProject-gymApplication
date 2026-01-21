package com.itSchool.finalSpringProject.service.impl;

import com.itSchool.finalSpringProject.entity.Equipment;
import com.itSchool.finalSpringProject.entity.GymClass;
import com.itSchool.finalSpringProject.entity.Member;
import com.itSchool.finalSpringProject.entity.Trainer;
import com.itSchool.finalSpringProject.model.GymClassDTO;
import com.itSchool.finalSpringProject.repository.EquipmentRepository;
import com.itSchool.finalSpringProject.repository.GymClassRepository;
import com.itSchool.finalSpringProject.repository.TrainerRepository;
import com.itSchool.finalSpringProject.service.GymClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GymClassServiceImpl implements GymClassService {

    private GymClassRepository gymClassRepository;
    private TrainerRepository trainerRepository;
    private EquipmentRepository equipmentRepository;

    @Autowired
    public GymClassServiceImpl(GymClassRepository gymClassRepository, TrainerRepository trainerRepository, EquipmentRepository equipmentRepository) {
        this.gymClassRepository = gymClassRepository;
        this.trainerRepository = trainerRepository;
        this.equipmentRepository = equipmentRepository;
    }

    @Override
    public GymClassDTO getClassById(Long id) {
        GymClass gymClass = gymClassRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("GymClass not found by " + id));

        return convertToClassDTO(gymClass);
    }

    @Override
    public List<GymClassDTO> getAllClasses() {

        return gymClassRepository.findAll().stream()
                .map(gymClass -> convertToClassDTO(gymClass))
                .collect(Collectors.toList());
    }

    @Override
    public GymClassDTO addClass(GymClassDTO gymClassDTO) {
        GymClass gymClass = gymClassRepository.save(convertToClass(gymClassDTO));
        return convertToClassDTO(gymClass);
    }

    @Override
    public GymClassDTO updateClass(GymClassDTO gymClassDTO) {
        GymClass classToUpdate = gymClassRepository.findById(gymClassDTO.getId())
                .orElseThrow(() -> new RuntimeException("Class not found by " + gymClassDTO.getId()));
        classToUpdate.setName(gymClassDTO.getName());
        classToUpdate.setDescription(gymClassDTO.getDescription());
        classToUpdate.setDurationMinutes(gymClassDTO.getDurationMinutes());
        classToUpdate.setCapacity(gymClassDTO.getCapacity());
        classToUpdate.setStartDateTime(gymClassDTO.getStartDateTime());

        GymClass updatedClass = gymClassRepository.save(classToUpdate);
        return convertToClassDTO(updatedClass);
    }

    @Override
    public void deleteClass(Long id) {
        if(gymClassRepository.existsById(id)){
            gymClassRepository.deleteById(id);
        } else{
            throw new RuntimeException("Class not found by " + id);
        }
    }

    @Override
    public GymClassDTO assignTrainer(Long classId, Long trainerId) {
        GymClass gymClass = gymClassRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class not found with id: " + classId));

        Trainer trainer = trainerRepository.findById(trainerId)
                .orElseThrow(() -> new RuntimeException("Trainer not found with id: " + trainerId));

        gymClass.setTrainer(trainer);
        gymClassRepository.save(gymClass);

        return convertToClassDTO(gymClass);
    }

    @Override
    public GymClassDTO addEquipmentToClass(Long classId, Long equipmentId) {
        GymClass gymClass = gymClassRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class not found: " + classId));

        Equipment equipment = equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new RuntimeException("Equipment not found: " + equipmentId));

        if (gymClass.getEquipments().contains(equipment)) {
            throw new RuntimeException("Equipment already added to class");
        }

        gymClass.getEquipments().add(equipment);
        gymClassRepository.save(gymClass);

        return convertToClassDTO(gymClass);
    }

    @Override
    public GymClassDTO removeEquipmentFromClass(Long classId, Long equipmentId) {
        GymClass gymClass = gymClassRepository.findById(classId)
                .orElseThrow(() -> new RuntimeException("Class not found: " + classId));

        Equipment equipment = equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new RuntimeException("Equipment not found: " + equipmentId));

        if (!gymClass.getEquipments().contains(equipment)) {
            throw new RuntimeException("Equipment not found in class");
        }

        gymClass.getEquipments().remove(equipment);
        gymClassRepository.save(gymClass);

        return convertToClassDTO(gymClass);
    }


    //==================================UTILS=================================

    private GymClassDTO convertToClassDTO(GymClass gymClass){

        GymClassDTO gymClassDTO = new GymClassDTO(
                gymClass.getId(),
                gymClass.getName(),
                gymClass.getDescription(),
                gymClass.getDurationMinutes(),
                gymClass.getCapacity(),
                gymClass.getStartDateTime());

        gymClassDTO.setMemberIds(gymClass.getMembers()
                        .stream().map(Member::getId)
                        .collect(Collectors.toList()));

        gymClassDTO.setEquipmentIds(gymClass.getEquipments()
                .stream().map(Equipment::getId)
                .collect(Collectors.toList()));

        Long trainerId = null;
        if (gymClass.getTrainer() != null) {
            trainerId = gymClass.getTrainer().getId();
        }

        gymClassDTO.setTrainerId(trainerId);

        return gymClassDTO;
    }

    private GymClass convertToClass(GymClassDTO gymClassDTO){

        return new GymClass(gymClassDTO.getName(), gymClassDTO.getDescription(),
                gymClassDTO.getDurationMinutes(), gymClassDTO.getCapacity(),
                gymClassDTO.getStartDateTime());
    }
}
