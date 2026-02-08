package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Result;
import com.example.demo.service.ResultService;

import java.util.*;


@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "http://localhost:4200")
public class ResultController {

	@Autowired
    private ResultService resultService;

    @PostMapping("/submit")
    @PreAuthorize("hasAuthority('ROLE_PLAYER')")
    public Result submit(@RequestParam Long quizId, @RequestParam Long userId, @RequestBody List<String> answers) {
        return resultService.submitQuiz(quizId, userId, answers);
    }
    
    @GetMapping("/leaderboard")
    @PreAuthorize("hasAnyAuthority('ROLE_PLAYER', 'ROLE_GAMEMASTER')")
    public List<Result> getLeaderboard() {
        return resultService.getLeaderboard(); 
    }
}