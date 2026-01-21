package com.itSchool.finalSpringProject.controller;

import com.itSchool.finalSpringProject.model.EquipmentDTO;
import com.itSchool.finalSpringProject.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipments")
public class EquipmentController {

    private EquipmentService equipmentService;

    @Autowired
    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @GetMapping("{id}")
    public EquipmentDTO getEquipmentById(@PathVariable Long id){
        return equipmentService.getEquipmentById(id);
    }

    @GetMapping
    public List<EquipmentDTO> getAllEquipment(){
        return equipmentService.getAllEquipment();
    }

    @PostMapping
    public EquipmentDTO addEquipment(@RequestBody EquipmentDTO equipmentDTO){
        return equipmentService.addEquipment(equipmentDTO);
    }

    @PutMapping
    public EquipmentDTO updateEquipment(@RequestBody EquipmentDTO equipmentDTO){
        return equipmentService.updateEquipment(equipmentDTO);
    }

    @DeleteMapping("{id}")
    public void deleteEquipment(@PathVariable Long id){
        equipmentService.deleteEquipment(id);
    }
}
