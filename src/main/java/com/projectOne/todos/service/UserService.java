package com.projectOne.todos.service;


import com.projectOne.todos.response.UserResponse;
import org.springframework.security.access.AccessDeniedException;

public interface UserService {
    UserResponse getUserInfo() throws AccessDeniedException;

}
