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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.exceptions.FeedbackDeletionException;
import com.examly.springapp.exceptions.FeedbackNotFoundException;
import com.examly.springapp.exceptions.UnsufficientFeedbackDataException;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.Feedback;
import com.examly.springapp.service.FeedbackService;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin
public class FeedbackController {

    private static final Logger logger = LoggerFactory.getLogger(FeedbackController.class);

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<Feedback> createFeedback(@RequestBody Feedback feedback)
            throws UnsufficientFeedbackDataException {
        Feedback savedFeedback = feedbackService.createFeedback(feedback);
        logger.info("Feedback created successsfully using post method");
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFeedback);
    }

    @GetMapping("/{feedbackId}")
    public ResponseEntity<Feedback> viewFeedbackById(@PathVariable Long feedbackId) throws FeedbackNotFoundException {
        Feedback feedback = feedbackService.viewFeedbackById(feedbackId);
        logger.info("Feedback retrieved by Id successfully");
        return ResponseEntity.status(HttpStatus.OK).body(feedback);
    }

    @GetMapping
    public ResponseEntity<List<Feedback>> viewAllFeedbacks() throws FeedbackNotFoundException {
        List<Feedback> feedbacks = feedbackService.viewAllFeedbacks();
        logger.info("Retrieved list of all feedbacks");
        return ResponseEntity.status(HttpStatus.OK).body(feedbacks);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Feedback>> viewFeedbacksByUser(@PathVariable Long userId)
            throws UserNotFoundException, FeedbackNotFoundException {
        List<Feedback> feedbacks = feedbackService.viewFeedbackByUser(userId);
        logger.info("Retrieved user by userId");
        return ResponseEntity.status(HttpStatus.OK).body(feedbacks);
    }

    @DeleteMapping("/{feedbackId}")
    public ResponseEntity<Feedback> deleteFeedback(@PathVariable Long feedbackId) throws FeedbackDeletionException {
        Feedback feedback = feedbackService.deleteFeedback(feedbackId);
        logger.info("Deleted feedback using Id successfully");
        return ResponseEntity.status(HttpStatus.OK).body(feedback);

    }

}