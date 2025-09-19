package com.codegym.feedbackorm.service;

import com.codegym.feedbackorm.entity.Feedback;
import com.codegym.feedbackorm.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

public interface FeedbackService {
    Feedback save(Feedback feedback);
    List<Feedback> getTodayFeedback();
    Feedback like(Long id);
}


