package com.codegym.feedbackorm.controller;

import com.codegym.feedbackorm.entity.Feedback;
import com.codegym.feedbackorm.repository.FeedbackRepository;
import com.codegym.feedbackorm.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/feedbacks")
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService; // Gọi qua interface

    @GetMapping("")
    public String getFeedbacks(Model model) {
        model.addAttribute("feedbacks", feedbackService.getTodayFeedback());
        model.addAttribute("newFeedback", new Feedback());
        return "feedback";
    }

    @PostMapping
    public String addFeedback(@ModelAttribute Feedback feedback) {
        feedbackService.save(feedback);
        return "redirect:/feedbacks";
    }

    @PostMapping("/{id}/like")
    public String likeFeedback(@PathVariable Long id) {
        feedbackService.like(id);
        return "redirect:/feedbacks";
    }
}
