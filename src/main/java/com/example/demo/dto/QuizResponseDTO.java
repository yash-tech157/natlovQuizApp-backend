package com.example.demo.dto;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuizResponseDTO {

	private Long id;
	private String title;
	private String description;
	private int questionsCount;
}
