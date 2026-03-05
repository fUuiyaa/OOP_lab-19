package com.example.chatsapp.configuration;


import com.example.chatsapp.model.UserModel;
import com.example.chatsapp.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.util.UUID;

@Component
@AllArgsConstructor
public class WebsocketEventListener {
    private final UserRepository userRepository;
    private final SimpMessageSendingOperations messagingTemplate;

    @EventListener
    public void onConnect(SessionConnectedEvent event) {
        userRepository.increaseUserCount();
        messagingTemplate
                .convertAndSend("/topic/user-number", userRepository.getUserCount());

        if (event.getUser() == null) {
            return;
        }

        String uuid = event.getUser().getName();
        UserModel user = userRepository.getUserByID(UUID.fromString(uuid));

        if (user != null) {
            user.setOnline(true);
            userRepository.addOnlineUser(user);
            messagingTemplate
                    .convertAndSend("/topic/user-list", userRepository.getOnlineUsers());

        }
    }

    @EventListener
    public void onDisconnect(SessionDisconnectEvent event) {
        userRepository.decreaseUserCount();
        messagingTemplate
                .convertAndSend("/topic/user-number", userRepository.getUserCount());

        if (event.getUser() == null) {
            return;
        }

        String uuid = event.getUser().getName();
        UserModel user = userRepository.getUserByID(UUID.fromString(uuid));

        if (user != null) {
            user.setOnline(false);
            userRepository.removeOnlineUser(UUID.fromString(uuid));
            userRepository.updateTypingStatus(user, false);
            messagingTemplate
                    .convertAndSend("/topic/user-list", userRepository.getOnlineUsers());
            messagingTemplate
                    .convertAndSend("/topic/typing", userRepository.getTypingUsers());
        }


    }


    @EventListener
    public void printUserEnter(SessionConnectedEvent event) {
        System.out.println("New user has joined");
        System.out.println(event.toString());
    }
}
