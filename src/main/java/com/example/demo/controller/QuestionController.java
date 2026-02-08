package com.example.demo.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Question;
import com.example.demo.service.QuestionService;


@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "http://localhost:4200")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    // Add new question to a quiz
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_GAMEMASTER')")
    public Question addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }

    // Get all questions for a specific quiz id
    @GetMapping("/quiz/{quizId}")
    @PreAuthorize("hasAnyAuthority('ROLE_PLAYER', 'ROLE_GAMEMASTER')")
    public List<Question> getByQuiz(@PathVariable Long quizId){
        return questionService.getQuestionByQuiz(quizId);
    }

    // UPDATE - Update a question by ID
//    @PutMapping("/{id}")
//    public ResponseEntity<?> updateQuestion(@PathVariable Long id, @RequestBody Question questionDetails) {
//        try {
//            Question updatedQuestion = questionService.updateQuestion(id, questionDetails);
//            return ResponseEntity.ok(updatedQuestion);
//        } catch (RuntimeException e) {
//            return ResponseEntity.notFound().build();
//        }
//    }

    // DELETE - Delete a question by ID
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_GAMEMASTER')")
    public ResponseEntity<?> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.ok().body("Question deleted successfully");
    }
    

    // OPTIONAL - Get a single question by ID
    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
        try {
            Question question = questionService.getQuestionById(id);
            return ResponseEntity.ok(question);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}