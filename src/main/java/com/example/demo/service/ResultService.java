package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Question;
import com.example.demo.entity.Result;
import com.example.demo.repository.QuestionRepository;
import com.example.demo.repository.ResultRepository;
import com.example.demo.repository.UserRepository; // Added import
import com.example.demo.repository.QuizRepository; // Added import

import java.time.LocalDateTime;
import java.util.*;

@Service
public class ResultService {

    @Autowired
    private ResultRepository resultRepo;

    @Autowired
    private QuestionRepository questionRepo;

    @Autowired
    private UserRepository userRepo; 

    @Autowired
    private QuizRepository quizRepo; 

    public Result submitQuiz(Long quizId, Long userId, List<String> userAnswers) {
     
        List<Question> questions = questionRepo.findByQuizId(quizId);
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            if (i < userAnswers.size() && 
                questions.get(i).getCorrectAnswer().equalsIgnoreCase(userAnswers.get(i))) {
                score++;
            }
        }

     
        Result result = new Result();
        result.setScore(score);
        result.setTimestamp(LocalDateTime.now());
        
        result.setUser(userRepo.findById(userId).orElse(null));
        result.setQuiz(quizRepo.findById(quizId).orElse(null));
        
        return resultRepo.save(result);
    }
    public Optional<Result> getResultById(Long id) {
        return resultRepo.findById(id);
    }
    
    public List<Result> getLeaderboard() {
        return resultRepo.findAllByOrderByScoreDesc();
    }
}