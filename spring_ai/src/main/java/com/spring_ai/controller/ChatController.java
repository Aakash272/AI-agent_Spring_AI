package com.spring_ai.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.spring_ai.DTO.ChatRequest;
import com.spring_ai.service.Service;

@Controller
public class ChatController {

    private final Service service;

    public ChatController(Service service) {
        this.service = service;
    }

    @GetMapping({"/", "/chat"})
    public String chatPage() {
        return "chat";
    }

    @PostMapping("/chat")
    @ResponseBody
    public ResponseEntity<Map<String, String>> chatApi(@RequestBody ChatRequest param) {
        Map<String, String> body = new HashMap<>();
        try {
            String response = service.response(param);
            body.put("reply", response);
            return ResponseEntity.ok(body);
        } catch (Exception e) {
            body.put("reply", "AI service is unavailable right now. Please try again in a moment.");
            body.put("error", e.getMessage());
            return ResponseEntity.status(200).body(body);
        }
    }
}
