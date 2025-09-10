package com.examly.springapp.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(TrainerDeletionException.class)
    public ResponseEntity<String> handleTrainerDeletionException(TrainerDeletionException e) {
        return ResponseEntity.status(404).body(e.getMessage());
    }

    @ExceptionHandler(DuplicateTrainerException.class)
    public ResponseEntity<String> handleDuplicateTrainerException(DuplicateTrainerException e) {
        return ResponseEntity.status(409).body(e.getMessage());
    }

    @ExceptionHandler(UnsufficientTrainerDataException.class)
    public ResponseEntity<String> handleUnsufficientTrainerData(UnsufficientTrainerDataException e) {
        return ResponseEntity.status(401).body(e.getMessage());
    }

    @ExceptionHandler(TrainerNotFoundException.class)
    public ResponseEntity<String> handleTraninerNotFound(FeedbackNotFoundException e) {
        return ResponseEntity.status(404).body(e.getMessage());
    }

    @ExceptionHandler(DuplicateRequirementException.class)
    public ResponseEntity<String> handleDuplicateRequirementException(DuplicateRequirementException e) {
        return ResponseEntity.status(401).body(e.getMessage());
    }

    @ExceptionHandler(UnsufficientRequirementDataException.class)
    public ResponseEntity<String> handleUnsufficientRequirementData(UnsufficientRequirementDataException e) {
        return ResponseEntity.status(401).body(e.getMessage());
    }

    @ExceptionHandler(RequirementNotFoundException.class)
    public ResponseEntity<String> handleRequirementNotFound(RequirementNotFoundException e) {
        return ResponseEntity.status(404).body(e.getMessage());
    }

    @ExceptionHandler(InvalidUserCredintialsException.class)
    public ResponseEntity<String> handleInvalidUserCredintials(InvalidUserCredintialsException e) {
        return ResponseEntity.status(401).body(e.getMessage());
    }

    @ExceptionHandler(DuplicateUsernameException.class)
    public ResponseEntity<String> handleDuplicateUsernameException(DuplicateUsernameException e) {
        return ResponseEntity.status(401).body(e.getMessage());
    }

    @ExceptionHandler(FeedbackNotFoundException.class)
    public ResponseEntity<String> handleFeedbackNotFound(FeedbackNotFoundException e) {
        return ResponseEntity.status(404).body(e.getMessage());
    }

    @ExceptionHandler(UnsufficientDataException.class)
    public ResponseEntity<String> handleUnsufficientData(UnsufficientDataException e) {
        return ResponseEntity.status(409).body(e.getMessage());
    }

    @ExceptionHandler(NoRequirementsFoundException.class)
    public ResponseEntity<String> handleNoRequirementsFoundException(NoRequirementsFoundException e) {
        return ResponseEntity.status(400).body(e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        Map<String, String> map = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error -> {
            map.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.status(400).body(map.toString());
    }
   
}
