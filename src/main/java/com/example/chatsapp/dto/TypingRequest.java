package com.example.chatsapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class TypingRequest {
    private UUID userID;
    private boolean typing;
}
