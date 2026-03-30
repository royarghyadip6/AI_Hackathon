package com.example.FirstSpringAi;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FirstSpringAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstSpringAiApplication.class, args);
	}

	/*
	// Basic testing
	@Bean
	public CommandLineRunner runner(ChatClient.Builder builder) {
		return args -> {
			// The builder will automatically pick up the configured Gemini provider
			System.out.println("Hi");
			ChatClient chatClient = builder.build();
			String response = chatClient.prompt("Tell me a joke on Engineer").call().content();
			System.out.println(response);
		};
	}
	*/
}
