package com.projectOne.todos.controller;


import com.projectOne.todos.response.UserResponse;
import com.projectOne.todos.service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name="Admin REST API endpoints")
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;


    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @Operation(summary="Get all users")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<UserResponse> getAllUser(){
        return adminService.getAllUser();
    }
    @Operation(summary="Promote User to ADMIN")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{userId}/role")
    public  UserResponse promoteToAdmin(@PathVariable @Min(1) long userId){
        return adminService.promoteToAdmin(userId);
    }

    @Operation(summary="Delete a normal user")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{userId}/role")
    public void deleteNonAdmin(@PathVariable @Min(1) long userId){
        adminService.deleteNonAdmin(userId);
    }

}
