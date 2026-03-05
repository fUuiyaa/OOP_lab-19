package com.example.chatsapp.configuration;

import org.springframework.http.server.ServerHttpRequest;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.support.DefaultHandshakeHandler;

import java.security.Principal;
import java.util.Map;

public class CustomHandshake extends DefaultHandshakeHandler {
    @Override
    protected Principal determineUser(ServerHttpRequest request, WebSocketHandler wsHandler, Map<String, Object> attributes) {
        // ws://localhost:8080/ws?uuid=<uuid>
        String query = request.getURI().getQuery();
        if (query == null || !query.contains("=")) {
            throw new IllegalArgumentException("Query string must contain uuid parameter");
        }
        String uuid = query.split("=")[1];
        if (uuid == null || uuid.trim().isEmpty()) {
            throw new IllegalArgumentException("UUID parameter cannot be empty");
        }
        return new StompPrincipal(uuid);
    }

}
