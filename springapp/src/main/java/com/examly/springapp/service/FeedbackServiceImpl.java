package com.examly.springapp.service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.exceptions.FeedbackDeletionException;
import com.examly.springapp.exceptions.FeedbackNotFoundException;
import com.examly.springapp.exceptions.UnsufficientFeedbackDataException;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.Feedback;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.FeedbackRepo;
import com.examly.springapp.repository.UserRepo;

@Service
public class FeedbackServiceImpl implements FeedbackService {
    private static final Logger logger = LoggerFactory.getLogger(FeedbackServiceImpl.class);
    @Autowired
    FeedbackRepo feedbackRepo;
    @Autowired
    UserRepo userRepo;

    @Override
    public Feedback createFeedback(Feedback feedback) throws UnsufficientFeedbackDataException {
        logger.info("Creating a Feedback");
        User user = userRepo.findById(feedback.getUser().getUserId()).orElse(null);
        if (user == null) {
            logger.error("Insufficient Feedback Data");
            throw new UnsufficientFeedbackDataException("Please provide valid feedback");
        }
        logger.info("Feedback created successfully");
        return feedbackRepo.save(feedback);
    }

    @Override
    public Feedback viewFeedbackById(Long feedbackId) throws FeedbackNotFoundException {
        logger.info("Retriving Feedback by Id");
        Feedback feedback = feedbackRepo.findById(feedbackId).orElse(null);
        if (feedback == null) {
            logger.error("Feedback not found");
            throw new FeedbackNotFoundException("Feedback does not exist");
        }
        return feedback;
    }

    @Override
    public List<Feedback> viewAllFeedbacks() throws FeedbackNotFoundException {
        logger.info("Retriving all Feedbacks");
        List<Feedback> feedbacks = feedbackRepo.findAll();
        if (feedbacks.isEmpty()) {
            logger.error("No feedbacks found");
            throw new FeedbackNotFoundException("There are no more feedbacks");
        }
        logger.info("List of all Feedbacks");
        return feedbacks;
    }

    @Override
    public Feedback deleteFeedback(Long feedbackId) throws FeedbackDeletionException {
        logger.info("Deleting Feedback");
        Feedback feedback = feedbackRepo.findById(feedbackId).orElse(null);
        if (feedback == null) {
            logger.error("Feedback not found");
            throw new FeedbackDeletionException("Feedback does not exist for deletion");
        }
        feedbackRepo.deleteById(feedbackId);
        logger.info("Feedback deleted successfully");
        return feedback;
    }

    @Override
    public List<Feedback> viewFeedbackByUser(Long userId) throws UserNotFoundException, FeedbackNotFoundException {
        logger.info("Retriving list of Feedbacks by User Id");
        User user = userRepo.findById(userId).orElse(null);
        List<Feedback> feedbacks = feedbackRepo.getAllFeedbacksByUser(userId);
        if (feedbacks.isEmpty()) {
            logger.error("Feedback not Found");
            throw new FeedbackNotFoundException("There are no more feedbacks");
        }
        if (user == null) {
            logger.error("User not found");
            throw new UserNotFoundException("No Users found");
        }
        logger.info("List of Feedbacks by User Id");
        return feedbacks;
    }
}