package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.exceptions.DuplicateRequirementException;
import com.examly.springapp.exceptions.NoRequirementsFoundException;
import com.examly.springapp.exceptions.RequirementNotFoundException;
import com.examly.springapp.exceptions.TrainerNotFoundException;
import com.examly.springapp.exceptions.UnsufficientRequirementDataException;
import com.examly.springapp.model.Requirement;

public interface RequirementService {

    Requirement addRequirement(Requirement requirement) throws UnsufficientRequirementDataException, DuplicateRequirementException;

    Requirement getRequirementById(long requirementId) throws RequirementNotFoundException;

    List<Requirement> getAllRequirements() throws NoRequirementsFoundException;

    Requirement updateRequirementById(long requirementId, Requirement requirement) throws RequirementNotFoundException;

    Requirement deleteRequirementById(long requirementId) throws RequirementNotFoundException;

    List<Requirement> viewRequirementsByTrainerId(long trainerId) throws TrainerNotFoundException;

}
