package com.examly.springapp.service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.exceptions.DuplicateRequirementException;
import com.examly.springapp.exceptions.NoRequirementsFoundException;
import com.examly.springapp.exceptions.RequirementNotFoundException;
import com.examly.springapp.exceptions.TrainerNotFoundException;
import com.examly.springapp.exceptions.UnsufficientRequirementDataException;
import com.examly.springapp.model.Requirement;
import com.examly.springapp.model.Trainer;
import com.examly.springapp.repository.RequirementRepo;
import com.examly.springapp.repository.TrainerRepo;

@Service
public class RequirementServiceImpl implements RequirementService {
    private static final Logger logger = LoggerFactory.getLogger(RequirementServiceImpl.class);
    @Autowired
    private RequirementRepo requirementRepo;
    @Autowired
    private TrainerRepo trainerRepo;

    @Override
    public Requirement addRequirement(Requirement requirement)
            throws UnsufficientRequirementDataException, DuplicateRequirementException {
        logger.info("Addition of Requirement");
        if (requirement == null) {
            logger.error("Requirement data unsufficient");
            throw new UnsufficientRequirementDataException("Requirement is unsufficient");
        }
        Requirement existRequirement = requirementRepo.findByTitle(requirement.getTitle());
        if (existRequirement != null) {
            logger.error("Duplicate Requirement exists");
            throw new DuplicateRequirementException("Requirement has the same data");
        }
        requirement = requirementRepo.save(requirement);
        logger.info("Requirement added successfully");
        return requirement;
    }

    @Override
    public Requirement getRequirementById(long requirementId) throws RequirementNotFoundException {
        logger.info("Retriving Requirement By Id");
        Requirement requirement = requirementRepo.findById(requirementId).orElse(null);
        if (requirement == null) {
            logger.error("Requirement doesn't exist");
            throw new RequirementNotFoundException("Requirement does not exist");
        }
        logger.info("Requirement Found");
        return requirement;

    }

    @Override
    public List<Requirement> getAllRequirements() throws NoRequirementsFoundException {
        logger.info("Retriving list of all Requirements");
        List<Requirement> listOfRequirement = requirementRepo.findAll();
        if (listOfRequirement.isEmpty()) {
            logger.error("No requirements found");
            throw new NoRequirementsFoundException("There are no more Requirements");
        }
        logger.info("List of all Requirements");
        return listOfRequirement;
    }

    @Override
    public Requirement updateRequirementById(long requirementId, Requirement requirement)
            throws RequirementNotFoundException {
        logger.info("Updating requirement by Id");
        Requirement existRequirement = requirementRepo.findById(requirementId).orElse(null);
        if (existRequirement == null) {
            logger.error("Requirement not found");

            throw new RequirementNotFoundException("Requirement not found for Updation");
        }
        // } else {
        // requirement.setRequirementId(requirementId);
        // requirement = requirementRepo.save(requirement);
        // logger.info("Requirement is updated successfully");
        // return requirement;
        // }
        else {
            existRequirement.setTitle(requirement.getTitle());
            existRequirement.setDescription(requirement.getDescription());
            existRequirement.setDepartment(requirement.getDepartment());
            existRequirement.setPostedDate(requirement.getPostedDate());
            existRequirement.setStatus(requirement.getStatus());
            existRequirement.setDuration(requirement.getDuration());
            existRequirement.setMode(requirement.getMode());
            existRequirement.setLocation(requirement.getLocation());
            existRequirement.setSkillLevel(requirement.getSkillLevel());
            existRequirement.setBudget(requirement.getBudget());
            existRequirement.setPriority(requirement.getPriority());
            existRequirement.setTrainer(requirement.getTrainer());
            logger.info("Requirement is updated successfully");
            return requirementRepo.save(existRequirement);
        }

    }

    @Override
    public Requirement deleteRequirementById(long requirementId) throws RequirementNotFoundException {
        logger.info("Deletion of Requirement");
        Requirement requirement = requirementRepo.findById(requirementId).orElse(null);
        if (requirement == null) {
            logger.error("No requirement found");
            throw new RequirementNotFoundException("No requirementId found for Deletion");
        }
        requirementRepo.deleteById(requirementId);
        logger.info("Requirement deleted successfully");
        return requirement;
    }

    @Override
    public List<Requirement> viewRequirementsByTrainerId(long trainerId) throws TrainerNotFoundException {
        logger.info("Retriving Requirement by Trainer Id");
        Trainer trainer = trainerRepo.findById(trainerId).orElse(null);
        if (trainer == null) {
            logger.error("Requirements not found for given Trainer Id");
            throw new TrainerNotFoundException("Requirements not found for given trainerId");
        }
        logger.info("List of Requirements according to Trainer Id");
        return requirementRepo.requirements(trainerId);

    }

}
