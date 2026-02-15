package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Result;
import com.example.demo.entity.User;
import com.example.demo.service.ResultService;
import com.example.demo.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "http://localhost:4200")
public class ResultController {

    @Autowired
    private ResultService resultService;

    @Autowired
    private UserService userService;

    // Submit quiz (JWT extracts user automatically)
    @PostMapping("/submit")
    @PreAuthorize("hasAuthority('ROLE_PLAYER')")
    public Result submit(
            @RequestParam Long quizId,
            @RequestBody List<String> answers,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User user = userService.findByEmail(email);

        return resultService.submitQuiz(quizId, user.getId(), answers);
    }

    // Get individual result
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_PLAYER', 'ROLE_GAMEMASTER')")
    public ResponseEntity<Result> getResultById(@PathVariable Long id) {

        return resultService.getResultById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Global leaderboard
    @GetMapping("/leaderboard")
    @PreAuthorize("hasAnyAuthority('ROLE_PLAYER', 'ROLE_GAMEMASTER')")
    public List<Result> getLeaderboard() {

        return resultService.getLeaderboard();
    }
}
