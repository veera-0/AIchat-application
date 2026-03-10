package com.ai.AIChat.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.anthropic.AnthropicChatOptions;
import org.springframework.ai.anthropic.api.AnthropicCacheOptions;
import org.springframework.ai.anthropic.api.AnthropicCacheStrategy;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ai.AIChat.model.ChatBotRequest;
import com.ai.AIChat.model.ChatBotResponse;

@Service
public class ChatServiceImpl implements ChatService{
	
	@Autowired
	private AnthropicChatModel anthropicChatModel;
	
	@Autowired
	private ChatClient chatClient;

	@Override
	public String handleUserQuery(String query) {
		
		String systemPrompt = "You are a senior software engineer and built to provide resolution to any issues.";
		
		ChatResponse response = anthropicChatModel.call(
				new Prompt(List.of(
						new SystemMessage(systemPrompt),
						new UserMessage(query)
						),
				AnthropicChatOptions.builder()
					.model("claude-sonnet-4-5-20250929")
					.cacheOptions(AnthropicCacheOptions.builder()
							.strategy(AnthropicCacheStrategy.SYSTEM_ONLY)
							.build())
					.maxTokens(1500)
					.build()
				)
			);
				
			return response.getResult().getOutput().getText();
				
	}

	@Override
	public ChatBotResponse chat(ChatBotRequest chatRequest) {
		UUID chatId = Optional.ofNullable(chatRequest.chatId()).orElse(UUID.randomUUID());
		
		String response = chatClient
				.prompt()
				.user(chatRequest.question())
				.advisors(advisor -> advisor.param("chat_memory_conversation_id", chatId))
				.call()
				.content();
		
		return new ChatBotResponse(chatId,response);
	}

}
