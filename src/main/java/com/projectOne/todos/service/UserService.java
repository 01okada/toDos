package com.projectOne.todos.service;


import com.projectOne.todos.request.PasswordUpdateRequest;
import com.projectOne.todos.response.UserResponse;


public interface UserService {
    UserResponse getUserInfo();
    void deleteUser();
    void updatePassword(PasswordUpdateRequest passwordUpdateRequest);
}
