package com.itSchool.finalSpringProject.controller;

import com.itSchool.finalSpringProject.model.TrainerDTO;
import com.itSchool.finalSpringProject.service.TrainerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trainers")
public class TrainerController {

    private final TrainerService trainerService;

    @Autowired
    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @GetMapping("{id}")
    public TrainerDTO getTrainerById(@PathVariable Long id){
        return trainerService.getTrainerById(id);
    }

    @GetMapping
    public List<TrainerDTO> getAllTrainers(){
        return trainerService.getAllTrainers();
    }

    @PostMapping
    public TrainerDTO addTrainer(@RequestBody TrainerDTO trainerDTO){
        return trainerService.addTrainer(trainerDTO);
    }

    @PutMapping("{id}")
    public TrainerDTO updateTrainer(@PathVariable Long id,  @RequestBody TrainerDTO trainerDTO){
        return trainerService.updateTrainer(trainerDTO);

    }

    @DeleteMapping("{id}")
    public void deleteTrainer(@PathVariable Long id){
        trainerService.deleteTrainer(id);
    }
}
