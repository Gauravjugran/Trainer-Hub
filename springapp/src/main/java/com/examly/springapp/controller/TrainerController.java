package com.examly.springapp.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.exceptions.DuplicateTrainerException;
import com.examly.springapp.exceptions.TrainerDeletionException;
import com.examly.springapp.exceptions.TrainerNotFoundException;
import com.examly.springapp.exceptions.UnsufficientTrainerDataException;
import com.examly.springapp.model.Trainer;
import com.examly.springapp.service.TrainerService;

@RestController
@RequestMapping("/api/trainer")
@CrossOrigin
public class TrainerController {

    private static final Logger logger = LoggerFactory.getLogger(FeedbackController.class);

    @Autowired
    private TrainerService trainerService;

    @PostMapping
    public ResponseEntity<Trainer> addTrainer(@RequestBody Trainer trainer)
            throws DuplicateTrainerException, UnsufficientTrainerDataException {
        Trainer newTrainer = trainerService.addTrainer(trainer);
        logger.info("Trainer added successsfully using post method");
        return ResponseEntity.status(HttpStatus.CREATED).body(newTrainer);
    }

    @GetMapping("/{trainerId}")
    public ResponseEntity<Trainer> viewTrainerById(@PathVariable long trainerId) throws TrainerNotFoundException {
        Trainer trainer = trainerService.viewTrainerById(trainerId);
        logger.info("Trainer retrieved by Id successfully");
        return ResponseEntity.status(HttpStatus.OK).body(trainer);
    }

    @GetMapping
    public ResponseEntity<List<Trainer>> viewAllTrainers() throws TrainerNotFoundException {
        List<Trainer> allTrainers = trainerService.viewAllTrainers();
        logger.info("Retrieved list of all Trainers successfully");
        return ResponseEntity.status(HttpStatus.OK).body(allTrainers);
    }

    @PutMapping("/{trainerId}")
    public ResponseEntity<Trainer> updateTrainer(@PathVariable long trainerId, @RequestBody Trainer trainer)
            throws TrainerNotFoundException {
        Trainer updatedTrainer = trainerService.updateTrainer(trainerId, trainer);
        logger.info("Trainer updated by using Id successfully");
        return ResponseEntity.status(HttpStatus.OK).body(updatedTrainer);
    }

    @DeleteMapping("/{trainerId}")
    public ResponseEntity<Trainer> deleteTrainer(@PathVariable long trainerId) throws TrainerDeletionException {
        Trainer trainer = trainerService.deleteTrainer(trainerId);
        logger.info("Deleted trainer by using requirementId successfully");
        return ResponseEntity.status(HttpStatus.OK).body(trainer);
    }
}