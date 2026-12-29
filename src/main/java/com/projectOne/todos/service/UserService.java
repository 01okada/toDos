package com.projectOne.todos.service;


import com.projectOne.todos.response.UserResponse;


public interface UserService {
    UserResponse getUserInfo();
    void deleteUser();
}
