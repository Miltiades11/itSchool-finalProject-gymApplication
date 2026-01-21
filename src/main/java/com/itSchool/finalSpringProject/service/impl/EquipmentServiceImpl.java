package com.itSchool.finalSpringProject.service.impl;

import com.itSchool.finalSpringProject.entity.Equipment;
import com.itSchool.finalSpringProject.model.EquipmentDTO;
import com.itSchool.finalSpringProject.repository.EquipmentRepository;
import com.itSchool.finalSpringProject.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipmentServiceImpl implements EquipmentService {

    private EquipmentRepository equipmentRepository;

    @Autowired
    public EquipmentServiceImpl(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    @Override
    public EquipmentDTO getEquipmentById(Long id) {

        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipment not found by id:" + id));
        return convertToEquipmentDTO(equipment);
    }

    @Override
    public List<EquipmentDTO> getAllEquipment() {

        return equipmentRepository.findAll().stream()
                .map(equipment -> convertToEquipmentDTO(equipment))
                .collect(Collectors.toList());
    }

    @Override
    public EquipmentDTO addEquipment(EquipmentDTO equipmentDTO) {

        Equipment equipment = new Equipment(equipmentDTO.getName(), equipmentDTO.getType(),
                equipmentDTO.getBrand());

        LocalDate date = LocalDate.now();
        equipment.setLastMaintenance(date);
        equipment.setNextMaintenance(date.plusMonths(6));

        Equipment savedEquipment = equipmentRepository.save(equipment);

        return convertToEquipmentDTO(savedEquipment);
    }

    @Override
    public EquipmentDTO updateEquipment(EquipmentDTO equipmentDTO) {

        Equipment equipmentToUpdate = equipmentRepository.findById(equipmentDTO.getId())
                .orElseThrow(() -> new RuntimeException("Equipment not found by id:" + equipmentDTO.getId()));
        equipmentToUpdate.setName(equipmentDTO.getName());
        equipmentToUpdate.setBrand(equipmentDTO.getBrand());

        if(equipmentDTO.getLastMaintenance() != null){
            equipmentToUpdate.setLastMaintenance(equipmentDTO.getLastMaintenance());
            equipmentToUpdate.setNextMaintenance(equipmentDTO.getNextMaintenance().plusMonths(6));
        }

        Equipment updatedEquipment = equipmentRepository.save(equipmentToUpdate);
        return convertToEquipmentDTO(updatedEquipment);
    }

    @Override
    public void deleteEquipment(Long id) {
        if(equipmentRepository.existsById(id)){
            equipmentRepository.deleteById(id);
        } else{
            throw new RuntimeException("Equipment not found by id:" + id);
        }
    }

    @Override
    public LocalDate updateLastMaintenance(Long id, LocalDate localDate) {
        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipment not found"));

        equipment.setLastMaintenance(localDate);

        LocalDate nextMaintenance = localDate.plusMonths(6);
        equipment.setNextMaintenance(nextMaintenance);

        equipmentRepository.save(equipment);

        return localDate;
    }

    @Override
    public LocalDate getNextMaintenance(Long id) {
        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipment not found"));

        return equipment.getNextMaintenance();
    }

    //==============================UTILS====================================

    private EquipmentDTO convertToEquipmentDTO(Equipment equipment){

        return new EquipmentDTO(equipment.getId(), equipment.getName(), equipment.getType(),
                equipment.getBrand(), equipment.getLastMaintenance(), equipment.getNextMaintenance());
    }

    private Equipment convertToEquipment(EquipmentDTO equipmentDTO){

        return new Equipment(equipmentDTO.getName(), equipmentDTO.getType(),
                equipmentDTO.getBrand());
    }
}
