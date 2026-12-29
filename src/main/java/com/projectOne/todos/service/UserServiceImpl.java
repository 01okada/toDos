package com.projectOne.todos.service;



import com.projectOne.todos.entity.Authority;
import com.projectOne.todos.entity.User;
import com.projectOne.todos.repository.UserRepository;
import com.projectOne.todos.response.UserResponse;
import com.projectOne.todos.util.FindAuthenticatedUser;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final FindAuthenticatedUser findAuthenticatedUser;

    public UserServiceImpl(UserRepository userRepository, FindAuthenticatedUser findAuthenticatedUser) {
        this.userRepository = userRepository;
        this.findAuthenticatedUser = findAuthenticatedUser;
    }


    @Transactional(readOnly = true)
    @Override
    public UserResponse getUserInfo() throws AccessDeniedException {
       User user = findAuthenticatedUser.getAuthenticateduser();
        return new UserResponse(
                user.getId(),
                user.getAuthorities().stream().map(auth ->(Authority) auth).toList(),
                user.getEmail(),
                user.getFirstName() + " " + user.getLastName()
        );

    }

    @Override
    public void deleteUser() {
       User user = findAuthenticatedUser.getAuthenticateduser();

        if (isLastAdmin(user)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Admin cannot delete itself");
        }
        userRepository.delete(user);

    }

    private boolean isLastAdmin(User user){
        boolean isAdmin = user.getAuthorities().stream()
                .anyMatch(authority -> "ADMIN".equals(authority.getAuthority()));

        if (isAdmin) {
            long adminCount = userRepository.countAdminUsers();
            return adminCount <= 1;
        }

        return false;

    }
}
