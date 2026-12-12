package com.java.ai.chat.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.ai.chat.ReviewRequest;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/ai")
public class ChatController {
	
	private final ChatClient chatClient;
	
	public ChatController(ChatClient.Builder builder) {
		this.chatClient=builder.build();
	}
	
	@GetMapping("/chat")
	public String chat(@RequestParam String question) {
		return chatClient.prompt().user(question).call().content();
	}
	
	
	/* java concept Explaner */
	@PostMapping("/explain")
	public String explain(@RequestBody ReviewRequest request) {
		System.out.println(" request "+request.toString());
		return chatClient.prompt()
				.system("""
						you are an experienced java developer.
						
						review the java submitted code.
						Identify:
						1. bugs
						2. performance issues
						3. code quality
						4. best practices
						5. Improved code
						
						Explain everything in simple language.
						
						""")
				.user(request.getCode())
				.call()
				.content();
						
	}
}
