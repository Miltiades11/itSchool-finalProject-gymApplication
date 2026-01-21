package com.itSchool.finalSpringProject.service;

import com.itSchool.finalSpringProject.model.EquipmentDTO;

import java.time.LocalDate;
import java.util.List;

public interface EquipmentService {

    EquipmentDTO getEquipmentById(Long id);

    List<EquipmentDTO> getAllEquipment();

    EquipmentDTO addEquipment(EquipmentDTO equipmentDTO);

    EquipmentDTO updateEquipment(EquipmentDTO equipmentDTO);

    void deleteEquipment(Long id);

    LocalDate updateLastMaintenance(Long id, LocalDate localDate);

    LocalDate getNextMaintenance(Long id);
}
