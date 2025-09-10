package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.exceptions.FeedbackDeletionException;
import com.examly.springapp.exceptions.FeedbackNotFoundException;
import com.examly.springapp.exceptions.UnsufficientFeedbackDataException;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.Feedback;

public interface FeedbackService {

    Feedback createFeedback(Feedback feedback) throws UnsufficientFeedbackDataException;

    Feedback viewFeedbackById(Long feedbackId) throws FeedbackNotFoundException;

    List<Feedback> viewAllFeedbacks() throws FeedbackNotFoundException;

    Feedback deleteFeedback(Long feedbackId) throws FeedbackDeletionException;

    List<Feedback> viewFeedbackByUser(Long userId) throws UserNotFoundException, FeedbackNotFoundException;

}
