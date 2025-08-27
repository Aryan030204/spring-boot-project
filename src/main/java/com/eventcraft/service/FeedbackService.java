package com.eventcraft.service;

import com.eventcraft.model.Feedback;
import com.eventcraft.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public Feedback giveFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }
}
