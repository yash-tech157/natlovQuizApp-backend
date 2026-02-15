package com.example.demo.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class UserDTO {

	private Long id;
    private String email;
    private String name;
    private String role; 
    private String provider;
}
