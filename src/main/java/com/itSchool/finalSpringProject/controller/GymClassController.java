package com.itSchool.finalSpringProject.controller;

import com.itSchool.finalSpringProject.model.GymClassDTO;
import com.itSchool.finalSpringProject.service.GymClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/classes")
public class GymClassController {

    private final GymClassService gymClassService;

    @Autowired
    public GymClassController(GymClassService gymClassService) {
        this.gymClassService = gymClassService;
    }

    @GetMapping("{id}")
    public GymClassDTO getClassById(@PathVariable Long id){
        return gymClassService.getClassById(id);
    }

    @GetMapping
    public List<GymClassDTO> getAllClasses(){
        return gymClassService.getAllClasses();
    }

    @PostMapping
    public GymClassDTO addClass(@RequestBody GymClassDTO gymClassDTO){
        return gymClassService.addClass(gymClassDTO);
    }

    @PutMapping
    public GymClassDTO updateClass(@RequestBody GymClassDTO gymClassDTO){
        return gymClassService.updateClass(gymClassDTO);
    }

    @DeleteMapping("{id}")
    public void deleteClass(@PathVariable Long id){
        gymClassService.deleteClass(id);
    }

    @PatchMapping("{classId}/trainers/{trainerId}")
    public GymClassDTO assignTrainerToClass(@PathVariable Long classId, @PathVariable Long trainerId) {
        return gymClassService.assignTrainer(classId, trainerId);
    }

    @PatchMapping("{classId}/equipment/{equipmentId}")
    public GymClassDTO addEquipmentToClass(@PathVariable Long classId, @PathVariable Long equipmentId) {
        return gymClassService.addEquipmentToClass(classId, equipmentId);
    }

    @DeleteMapping("{classId}/equipments/{equipmentId}")
    public GymClassDTO removeEquipmentFromClass(@PathVariable Long classId, @PathVariable Long equipmentId) {
        return gymClassService.removeEquipmentFromClass(classId, equipmentId);
    }
}
