package com.example.chatsapp.controller;


import com.example.chatsapp.dto.CreateMessage;
import com.example.chatsapp.repository.MessageRepository;
import com.example.chatsapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class WebsocketController {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final SimpMessageSendingOperations messagingTemplate;


    // /app/chat/message
    @MessageMapping("/chat/message")
    public void sendMessage(@Payload CreateMessage createMessage, Principal principal) {
        boolean isOperationSuccess = messageRepository
                .sendMessage(createMessage.getUserID(), createMessage.getMessage());
        if (isOperationSuccess) {
            messagingTemplate
                    .convertAndSend("/topic/messages", messageRepository.getMessages());
            //broadcast new message to all users
        }
        else {
            messagingTemplate.convertAndSendToUser( principal.getName(), "/queue/errors", "Fail to send Message");
            //unicast to user that your operation failed.
        }

        //broadcast to /topic/messages
    }
}
