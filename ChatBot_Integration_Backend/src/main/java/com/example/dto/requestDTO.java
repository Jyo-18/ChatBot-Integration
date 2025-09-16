package com.example.dto;

import java.util.List;

public record requestDTO(String model, List<Message> messages) {
	
	public static record Message(String role, String content) {}


	
	
}
