package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.service.InterviewFeedbackService;
import java.util.List;

@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {

    @Autowired
    private InterviewFeedbackService interviewFeedbackService;

    @PostMapping
    public ResponseEntity<InterviewFeedback> addInterviewFeedback(@RequestBody InterviewFeedback interviewFeedback) {
        return new ResponseEntity<>(interviewFeedbackService.addInterviewFeedback(interviewFeedback), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAllInterviewFeedbacks() {
        return ResponseEntity.ok(interviewFeedbackService.getAllInterviewFeedbacks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InterviewFeedback> getInterviewFeedbackById(@PathVariable Long id) {
        return ResponseEntity.ok(interviewFeedbackService.getInterviewFeedbackById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InterviewFeedback> updateInterviewFeedback(@PathVariable Long id, @RequestBody InterviewFeedback interviewFeedback) {
        return ResponseEntity.ok(interviewFeedbackService.updateInterviewFeedback(id, interviewFeedback));
    }
    
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<InterviewFeedback>> getFeedbacksByJobApplication(@PathVariable Long applicationId) {
        return ResponseEntity.ok(interviewFeedbackService.getFeedbacksByJobApplication(applicationId));
    }
}
