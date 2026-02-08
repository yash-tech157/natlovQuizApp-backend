package com.example.demo.service;



// Ensure this matches the fix above
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.QuizResponseDTO;
import com.example.demo.entity.Quiz;
import com.example.demo.repository.QuizRepository;

import java.util.List;
import java.util.stream.Collectors;
import java.util.*;

@Service
public class QuizService {
    @Autowired
    private QuizRepository quizRepository;

    public List<QuizResponseDTO> getAllQuizzes() {
        return quizRepository.findAll().stream()
            .map(quiz -> new QuizResponseDTO(
                quiz.getId(), 
                quiz.getTitle(), 
                quiz.getDescription(), 
                quiz.getQuestionCount() // Uses the renamed field from your Entity
            )).collect(Collectors.toList());
    }
 // Add this method inside your QuizService class
    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));
    }

    public Quiz saveQuiz(Quiz quiz) {
    	if (quiz.getQuestionsList() != null) {
            quiz.getQuestionsList().forEach(q -> q.setQuiz(quiz));
        }
        return quizRepository.save(quiz); // Error will disappear after package fix
    }

    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id); // Error will disappear after package fix
    }
}