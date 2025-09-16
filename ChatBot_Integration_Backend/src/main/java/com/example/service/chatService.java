package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;

import com.example.dto.promptRequest;
import com.example.dto.requestDTO;
import com.example.dto.responseDTO;

@org.springframework.stereotype.Service
public class chatService {
	
	private final RestClient restClient;
	
	public chatService(RestClient restClient) {
		this.restClient=restClient;
	}
	
	@Value("${openapi.api.model}")
	private String model;
	
	@Value("${openapi.api.key}")
	private String token;
	
	public String getResponse(promptRequest promptrequest) {
		requestDTO rDTO= new requestDTO(model, 
				List.of(new requestDTO.Message("user",promptrequest.prompt())));
		
		responseDTO response=restClient.post().uri("")
							.header("Authorization","Bearer "+token)
							.header("Content-Type", "application/json")
							.body(rDTO)
							.retrieve()
							.body(responseDTO.class);
		
		return response.choices().get(0).message().content();
		
		
	}
}
