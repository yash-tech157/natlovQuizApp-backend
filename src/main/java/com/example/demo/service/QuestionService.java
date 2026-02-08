package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Question;
import com.example.demo.repository.QuestionRepository;

import java.util.*;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepo;

    public Question addQuestion(Question question) {
        return questionRepo.save(question);
    }

    public List<Question> getQuestionByQuiz(Long quizId) {
        return questionRepo.findByQuizId(quizId);
    }

    // Get question by ID
    public Question getQuestionById(Long id) {
        return questionRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
    }

    // Update question
    public Question updateQuestion(Long id, Question questionDetails) {
        Question question = questionRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));

        question.setQuestionText(questionDetails.getQuestionText());
        question.setOptionA(questionDetails.getOptionA());
        question.setOptionB(questionDetails.getOptionB());
        question.setOptionC(questionDetails.getOptionC());
        question.setOptionD(questionDetails.getOptionD());
        question.setCorrectAnswer(questionDetails.getCorrectAnswer());
        
        // Update quiz if provided
        if (questionDetails.getQuiz() != null) {
            question.setQuiz(questionDetails.getQuiz());
        }

        return questionRepo.save(question);
    }

    // Delete question
    public void deleteQuestion(Long id) {
        Question question = questionRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
        questionRepo.delete(question);
    }
}