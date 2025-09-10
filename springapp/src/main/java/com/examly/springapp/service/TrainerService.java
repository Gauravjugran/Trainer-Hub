package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.exceptions.DuplicateTrainerException;
import com.examly.springapp.exceptions.TrainerDeletionException;
import com.examly.springapp.exceptions.TrainerNotFoundException;
import com.examly.springapp.exceptions.UnsufficientTrainerDataException;
import com.examly.springapp.model.Trainer;

public interface TrainerService {

    Trainer addTrainer(Trainer trainer) throws DuplicateTrainerException, UnsufficientTrainerDataException;

    Trainer viewTrainerById(long trainerId) throws TrainerNotFoundException;

    List<Trainer> viewAllTrainers() throws TrainerNotFoundException;

    Trainer updateTrainer(long trainerId, Trainer trainer) throws TrainerNotFoundException;

    Trainer deleteTrainer(long trainerId) throws TrainerDeletionException;

}