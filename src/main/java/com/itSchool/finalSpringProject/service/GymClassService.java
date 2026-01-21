package com.itSchool.finalSpringProject.service;

import com.itSchool.finalSpringProject.model.GymClassDTO;

import java.util.List;

public interface GymClassService {

    GymClassDTO getClassById(Long id);

    List<GymClassDTO> getAllClasses();

    GymClassDTO addClass(GymClassDTO gymClassDTO);

    GymClassDTO updateClass(GymClassDTO gymClassDTO);

    void deleteClass(Long id);

    GymClassDTO assignTrainer(Long classId, Long trainerId);

    GymClassDTO addEquipmentToClass(Long classId, Long equipmentId);

    GymClassDTO removeEquipmentFromClass(Long classId, Long equipmentId);

}
