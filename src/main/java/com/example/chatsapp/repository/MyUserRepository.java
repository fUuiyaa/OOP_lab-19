package com.example.chatsapp.repository;


import com.example.chatsapp.model.UserModel;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class MyUserRepository implements UserRepository{
    private final Map<UUID, UserModel> users = new HashMap<>();
    private int userCount = 0;
    private final Set<UserModel> onlineUsers = Collections.synchronizedSet(new HashSet<>());
    private final Set<UserModel> typingUsers = Collections.synchronizedSet(new HashSet<>());

    @Override
    public UUID addUser(String username) {
        UserModel userModel = new UserModel(UUID.randomUUID(), username, false);
        users.put(userModel.getUserID(), userModel);
        return userModel.getUserID();
    }

    @Override
    public UserModel getUserByID(UUID id) {
        return users.get(id);
    }

    @Override
    public int getUserCount() {
        return userCount;
    }

    @Override
    public void increaseUserCount() {
        userCount++;
    }

    @Override
    public void decreaseUserCount() {
        userCount--;
    }

    @Override
    public void addOnlineUser(UserModel user) {
        onlineUsers.add(user);
    }

    @Override
    public void removeOnlineUser(UUID userID) {
        onlineUsers.removeIf(user -> user.getUserID().equals(userID));
    }

    @Override
    public Set<UserModel> getOnlineUsers() {
        return onlineUsers;
    }

    @Override
    public void updateTypingStatus(UserModel user, boolean isTyping) {
        if (isTyping) {
            typingUsers.add(user);
        } else {
            typingUsers.remove(user);
        }
    }

    @Override
    public Set<UserModel> getTypingUsers() {
        return typingUsers;
    }

}
