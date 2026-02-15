package com.example.demo.service;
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
                quiz.getQuestionCount() 
            )).collect(Collectors.toList());
    }

    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));
    }

    public Quiz saveQuiz(Quiz quiz) {
    	if (quiz.getQuestionsList() != null) {
            quiz.getQuestionsList().forEach(q -> q.setQuiz(quiz));
        }
        return quizRepository.save(quiz); 
    }

public void deleteQuiz(Long id) {
    if (quizRepository.existsById(id)) {
        quizRepository.deleteById(id);
    } else {
        throw new RuntimeException("Quiz not found with id: " + id);
    }
}
}