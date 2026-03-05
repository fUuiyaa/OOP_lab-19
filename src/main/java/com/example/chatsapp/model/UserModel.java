package com.example.chatsapp.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;
import java.util.UUID;


@AllArgsConstructor
@Getter
@Setter
public class UserModel {
    private UUID userID;
    private String username;
    private boolean online;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserModel)) return false;
        UserModel that = (UserModel) o;
        return Objects.equals(userID, that.userID);

    }

    @Override
    public int hashCode() {
        return Objects.hash(userID);
    }
}
