package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.QuizResponseDTO;
import com.example.demo.entity.Quiz;
import com.example.demo.service.QuizService;

import java.util.*;

@RestController
@RequestMapping("/api/quizzes")
@CrossOrigin(origins = "http://localhost:4200")

public class QuizController {

    @Autowired
    private QuizService quizService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_PLAYER', 'ROLE_GAMEMASTER')")
    public List<QuizResponseDTO> getAll() {
        return quizService.getAllQuizzes();
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_GAMEMASTER')")
    public Quiz create(@RequestBody Quiz quiz) {
        return quizService.saveQuiz(quiz);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_GAMEMASTER')")
    public Quiz update (@PathVariable Long id, @RequestBody Quiz quizDetails) {
    	Quiz existingQuiz = quizService.getQuizById(id);;
    	existingQuiz.setTitle(quizDetails.getTitle());
    	existingQuiz.setDescription(quizDetails.getDescription());
    	existingQuiz.setQuestionCount(quizDetails.getQuestionCount());
    	return quizService.saveQuiz(existingQuiz);
    	
    	
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_GAMEMASTER')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        quizService.deleteQuiz(id);
        return ResponseEntity.ok().body("Quiz deleted successfully");
    }
}