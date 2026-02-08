package com.example.demo.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class UserDTO {

	private Long id;
    private String email;
    private String name;
    private String role; // Sent as a String (e.g., "ROLE_PLAYER") for easy frontend handling
    private String provider;
}
