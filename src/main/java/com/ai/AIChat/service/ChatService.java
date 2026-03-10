package com.ai.AIChat.service;

import com.ai.AIChat.model.ChatBotRequest;
import com.ai.AIChat.model.ChatBotResponse;

public interface ChatService {
	
	public String handleUserQuery(String query);
	
	public ChatBotResponse chat(ChatBotRequest chatRequest);

}
