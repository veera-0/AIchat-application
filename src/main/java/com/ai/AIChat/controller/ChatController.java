package com.ai.AIChat.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.AIChat.model.ChatBotRequest;
import com.ai.AIChat.model.ChatBotResponse;
import com.ai.AIChat.service.ChatService;

@RestController
@RequestMapping("/api")
public class ChatController {
	
	@Autowired
	private ChatService chatService;
	
	@PostMapping("/ask")
	public String chat(@RequestBody ChatRequest req) {
		System.out.println("Prompt: "+req.query());
		String response = chatService.handleUserQuery(req.query());
		return response;
	}
	
	@PostMapping("/chat")
	public ResponseEntity<ChatBotResponse> chat(@RequestBody ChatBotRequest chatRequest){
		
		ChatBotResponse chatResponse = chatService.chat(chatRequest);
		
		return ResponseEntity.ok(chatResponse);
		
	}

}
