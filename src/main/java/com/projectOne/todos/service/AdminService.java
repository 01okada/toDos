package com.projectOne.todos.service;

import com.projectOne.todos.response.UserResponse;
import org.springframework.stereotype.Service;

import java.util.List;


public interface AdminService {
    List<UserResponse> getAllUser();
    UserResponse promoteToAdmin(long userId);
    void deleteNonAdmin(long userId);
}
