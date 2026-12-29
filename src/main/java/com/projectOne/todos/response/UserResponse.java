package com.projectOne.todos.response;

import com.projectOne.todos.entity.Authority;

import java.util.List;

public class UserResponse {

    private long id;

    private String fullName;


    private String email;


    private List<Authority> authorities;

    public UserResponse(long id, List<Authority> authorities, String email, String fullName) {
        this.id = id;
        this.authorities = authorities;
        this.email = email;
        this.fullName = fullName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Authority> getAuthorities() {
        return authorities;
    }

    public void setAuthorities(List<Authority> authorities) {
        this.authorities = authorities;
    }
}
