package com.projectOne.todos.service;

import com.projectOne.todos.request.RegisterRequest;

public interface AuthenticationService {
    void register(RegisterRequest input) throws Exception;
}
