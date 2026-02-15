package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Result;

import java.util.*;


public interface ResultRepository extends JpaRepository<Result, Long>{

//	List<Result> findByUserId(Long userId);
//	List<Result> findTop10ByOrderByScoreDesc();
//
//	List<Result> findTop10ByQuizIdOrderByScoreDesc(Long quizId);
	
	List<Result> findAllByOrderByScoreDesc();
}
