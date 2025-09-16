package com.example.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class openAPIConfiguration {
	
	@Value("${openapi.api.url}")
	private String chatapi;

	@Bean
	public RestClient restClient() {
		return RestClient.builder().baseUrl(chatapi).build();
	}
	
	
}
