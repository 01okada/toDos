package com.projectOne.todos.service;

import com.projectOne.todos.entity.User;

import org.springframework.security.access.AccessDeniedException;

public interface UserService {
    User getUserInfo() throws AccessDeniedException;

}
