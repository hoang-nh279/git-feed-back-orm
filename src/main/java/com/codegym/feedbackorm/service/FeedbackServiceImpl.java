package com.codegym.feedbackorm.service;

import com.codegym.feedbackorm.entity.Feedback;
import com.codegym.feedbackorm.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FeedbackServiceImpl implements FeedbackService {
    @Autowired
    private FeedbackRepository repository;

    @Override
    public Feedback save(Feedback feedback) {
        return repository.save(feedback);
    }

    @Override
    public List<Feedback> getTodayFeedback() {
        return repository.findByCreatedDate(LocalDate.now());
    }

    @Override
    public Feedback like(Long id) {
        Feedback f = repository.findById(id).orElseThrow();
        f.setLikes(f.getLikes() + 1);
        return repository.save(f);
    }
}

