package com.example.chatsapp.repository;

import com.example.chatsapp.model.UserModel;

import java.util.Set;
import java.util.UUID;

public interface UserRepository {
    UUID addUser(String username);
    UserModel getUserByID(UUID id);
    int getUserCount();
    void increaseUserCount();
    void decreaseUserCount();

    // new methods
    void addOnlineUser(UserModel user);
    void removeOnlineUser(UUID userID);
    Set<UserModel> getOnlineUsers();

    void updateTypingStatus(UserModel user, boolean isTyping);
    Set<UserModel> getTypingUsers();
    //
}
