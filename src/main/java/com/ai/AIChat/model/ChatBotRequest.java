package com.ai.AIChat.model;

import java.util.UUID;

import jakarta.annotation.Nullable;

public record ChatBotRequest(@Nullable UUID chatId, String question) {

}
