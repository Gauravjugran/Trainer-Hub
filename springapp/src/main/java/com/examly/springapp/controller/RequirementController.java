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
import com.examly.springapp.exceptions.DuplicateRequirementException;
import com.examly.springapp.exceptions.NoRequirementsFoundException;
import com.examly.springapp.exceptions.RequirementNotFoundException;
import com.examly.springapp.exceptions.TrainerNotFoundException;
import com.examly.springapp.exceptions.UnsufficientRequirementDataException;
import com.examly.springapp.model.Requirement;
import com.examly.springapp.service.RequirementService;

@RestController
@RequestMapping("/api/requirement")
@CrossOrigin
public class RequirementController {

    private static final Logger logger = LoggerFactory.getLogger(RequirementController.class);

    @Autowired
    private RequirementService requirementService;

    @PostMapping
    public ResponseEntity<Requirement> addRequirement(@RequestBody Requirement requirement)
            throws UnsufficientRequirementDataException, DuplicateRequirementException {
        requirement = requirementService.addRequirement(requirement);
        logger.info("Requirement added successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(requirement);
    }

    @GetMapping("/{requirementId}")
    public ResponseEntity<Requirement> getRequirementById(@PathVariable long requirementId)
            throws RequirementNotFoundException {
        Requirement requirement = requirementService.getRequirementById(requirementId);
        logger.info("RequirementId retrieved successfully");
        return ResponseEntity.status(HttpStatus.OK).body(requirement);
    }

    @GetMapping
    public ResponseEntity<List<Requirement>> getAllRequirements() throws NoRequirementsFoundException {
        List<Requirement> listOfRequirements = requirementService.getAllRequirements();
        logger.info("List of all requiremnts are retrieved successfully");
        return ResponseEntity.status(HttpStatus.OK).body(listOfRequirements);
    }

    @PutMapping("/{requirementId}")
    public ResponseEntity<Requirement> updateRequirementById(@PathVariable long requirementId,
            @RequestBody Requirement requirement) throws RequirementNotFoundException {
        requirement = requirementService.updateRequirementById(requirementId, requirement);
        logger.info("Requirement updated by using Id successfully");
        return ResponseEntity.status(HttpStatus.OK).body(requirement);
    }

    @DeleteMapping("/{requirementId}")
    public ResponseEntity<Requirement> deleteRequirementById(@PathVariable long requirementId)
            throws RequirementNotFoundException {
        Requirement deletedRequirement = requirementService.deleteRequirementById(requirementId);
        logger.info("Deleted requirement  by using requirementId successfully");
        return ResponseEntity.status(HttpStatus.OK).body(deletedRequirement);
    }

    @GetMapping("/trainer/{trainerId}")
    public ResponseEntity<List<Requirement>> viewRequirementsByTrainerId(@PathVariable long trainerId)
            throws TrainerNotFoundException {
        List<Requirement> listOfRequirements = requirementService.viewRequirementsByTrainerId(trainerId);
        logger.info("Trainer retrieved by using trainerId successfully");
        return ResponseEntity.status(HttpStatus.OK).body(listOfRequirements);
    }
}
