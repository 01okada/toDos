package com.projectOne.todos.service;

import com.projectOne.todos.request.AuthenticationRequest;
import com.projectOne.todos.request.RegisterRequest;
import com.projectOne.todos.response.AuthenticationResponse;

public interface AuthenticationService {
    void register(RegisterRequest input) throws Exception;

    AuthenticationResponse login(AuthenticationRequest request);
}
