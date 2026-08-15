package com.spring_ai.service_imple;

import org.springframework.ai.chat.client.ChatClient;

import com.spring_ai.DTO.ChatRequest;
import com.spring_ai.service.Service;
import com.spring_ai.tool.OrderTool;

import lombok.RequiredArgsConstructor;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class ServiceImple implements Service {

    private final ChatClient chatClient;
    private final OrderTool order;

    @Override
    public String response(ChatRequest req) {
        try {
            return chatClient.prompt()
                    .user(req.getMessage())
                    .tools(order)
                    .call()
                    .content();
        } catch (Exception ex) {
            return "AI service is unavailable right now. Please try again in a moment.";
        }
    }
}