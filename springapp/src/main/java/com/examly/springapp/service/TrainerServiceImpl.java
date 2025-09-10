package com.examly.springapp.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.examly.springapp.exceptions.DuplicateTrainerException;
import com.examly.springapp.exceptions.TrainerDeletionException;
import com.examly.springapp.exceptions.TrainerNotFoundException;
import com.examly.springapp.exceptions.UnsufficientTrainerDataException;
import com.examly.springapp.model.Trainer;
import com.examly.springapp.repository.TrainerRepo;

@Service
public class TrainerServiceImpl implements TrainerService {
    private static final Logger logger = LoggerFactory.getLogger(TrainerServiceImpl.class);
    @Autowired
    private TrainerRepo trainerRepo;

    @Override
    public Trainer addTrainer(Trainer trainer) throws UnsufficientTrainerDataException, DuplicateTrainerException {
        logger.info("Creating a new Trainer");
        if (trainer == null) {
            logger.error("Trainer Data Insufficient");
            throw new UnsufficientTrainerDataException("Please provide trainer object");
        }
        Trainer existTrainer = trainerRepo.findByName(trainer.getName());
        if (existTrainer != null) {
            logger.error("Duplicate Trainer Found");
            throw new DuplicateTrainerException("Trainer already exists");
        }
        Trainer newTrainer = trainerRepo.save(trainer);
        logger.info("Trainer added successfully");
        return newTrainer;
    }

    @Override
    public Trainer viewTrainerById(long trainerId) throws TrainerNotFoundException {
        logger.info("Retriving trainer by Id");
        Trainer trainer = trainerRepo.findById(trainerId).orElse(null);
        if (trainer == null) {
            logger.error("Trainer not found");
            throw new TrainerNotFoundException("Trainer does not exist");
        }
        logger.info("Trainer Found");
        return trainer;
    }

    @Override
    public List<Trainer> viewAllTrainers() throws TrainerNotFoundException {
        logger.info("Retriving All the Trainers");
        List<Trainer> listOfTrainers = trainerRepo.findAll();
        if (listOfTrainers.isEmpty()) {
            logger.error("No Trainers Found");
            throw new TrainerNotFoundException("There are no more trainers");
        }
        logger.info("List of Trainers");
        return listOfTrainers;
    }

    @Override
    public Trainer updateTrainer(long trainerId, Trainer trainer) throws TrainerNotFoundException {
        logger.info("Updation of Trainers");
        Trainer existingTrainer = trainerRepo.findById(trainerId).orElse(null);
        if (existingTrainer == null) {
            logger.error("Trainer with Id " + trainerId + " not found");
            throw new TrainerNotFoundException("Updation trainer is failed");
        }
        trainer.setTrainerId(trainerId);
        logger.info("Trainer with Id " + trainerId + " updated successfully");
        return trainerRepo.save(trainer);
    }

    @Override
    public Trainer deleteTrainer(long trainerId) throws TrainerDeletionException {
        logger.info("Deletion of Trainer By Id");
        Trainer trainer = trainerRepo.findById(trainerId).orElse(null);
        if (trainer == null) {
            logger.error("Trainer with Id " + trainerId + " not found");
            throw new TrainerDeletionException("Trainer does not exist for deletion");

        }
        trainerRepo.deleteById(trainerId);
        logger.info("Trainer deleted successfully");
        return trainer;
    }

    private final Path fileStorageLocation = Paths.get("uploads")
            .toAbsolutePath().normalize();

    public void FileStorageService() {
        try {
            Files.createDirectories(fileStorageLocation);
        } catch (IOException ex) {
            throw new RuntimeException("Could not create directory for file storage", ex);
        }
    }

    public String storeFile(MultipartFile file) {
        try {
            String fileName = file.getOriginalFilename();
            Path targetLocation = this.fileStorageLocation.resolve(fileName);
            Files.copy(file.getInputStream(), targetLocation);
            return fileName;
        } catch (IOException ex) {
            throw new RuntimeException("Could not store file " + file.getOriginalFilename(), ex);
        }
    }

    public Path loadFile(String fileName) {
        return fileStorageLocation.resolve(fileName).normalize();
    }
}