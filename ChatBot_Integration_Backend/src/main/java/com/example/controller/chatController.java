package com.example.controller;

import com.example.dto.promptRequest;
import com.example.service.chatService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/chat")
public class chatController {

	private final chatService chatservice;

	
	public chatController(chatService chatservice) {
		this.chatservice = chatservice;
	}
	
	@PostMapping
	public String chat(@RequestBody promptRequest promptrequest) {
		return chatservice.getResponse(promptrequest);
		}
}
