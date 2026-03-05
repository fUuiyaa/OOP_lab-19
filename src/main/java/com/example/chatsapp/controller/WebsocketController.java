package com.example.chatsapp.controller;


import com.example.chatsapp.dto.CreateMessage;
import com.example.chatsapp.dto.DeleteMessage;
import com.example.chatsapp.dto.EditMessage;
import com.example.chatsapp.dto.TypingRequest;
import com.example.chatsapp.model.UserModel;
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
            messagingTemplate
                    .convertAndSendToUser( principal.getName(), "/queue/errors", "Failed to send Message");
            //unicast to user that your operation failed.
        }
        //broadcast to /topic/messages
    }

    @MessageMapping("/chat/delete-message")
    public void deleteMessage(@Payload DeleteMessage request, Principal principal) {
        boolean success = messageRepository
                .deleteMessage(request.getUserID(), request.getMessageID());

        if (success) {
            messagingTemplate
                    .convertAndSend("/topic/messages", messageRepository.getMessages());
        } else {
            messagingTemplate
                    .convertAndSendToUser( principal.getName(), "/queue/errors", "Failed to delete Message");
        }
    }

    @MessageMapping("/chat/edit-message")
    public void editMessage(@Payload EditMessage request, Principal principal) {

        boolean success = messageRepository.editMessage(
                request.getUserID(),
                request.getMessageID(),
                request.getNewMessage()
        );

        if (success) {
            messagingTemplate
                    .convertAndSend("/topic/messages", messageRepository.getMessages());
        } else {
            messagingTemplate
                    .convertAndSendToUser(principal.getName(), "/queue/errors", "Failed to edit Message");
        }
    }

    @MessageMapping("/chat/typing")
    public void typing(@Payload TypingRequest request) {
        UserModel user = userRepository.getUserByID(request.getUserID());

        if (user != null) {
            userRepository.updateTypingStatus(user, request.isTyping());

            messagingTemplate.convertAndSend("/topic/typing", userRepository.getTypingUsers());
        }
    }
}
