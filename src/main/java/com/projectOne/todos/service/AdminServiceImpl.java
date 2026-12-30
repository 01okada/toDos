package com.projectOne.todos.service;

import com.projectOne.todos.entity.Authority;
import com.projectOne.todos.entity.User;
import com.projectOne.todos.repository.UserRepository;
import com.projectOne.todos.response.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Service
public class AdminServiceImpl implements AdminService{

    private final UserRepository userRepository;


    public AdminServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Transactional(readOnly = true)
    @Override
    public List<UserResponse> getAllUser() {
        return StreamSupport.stream(userRepository.findAll().spliterator(), false)
                .map(this::convertToUserResponse).toList();
    }

    @Transactional
    @Override
    public UserResponse promoteToAdmin(long userId) {
        Optional<User> user= userRepository.findById(userId);

        if(user.isEmpty() || user.get().getAuthorities().stream().anyMatch(authority -> "ADMIN".equals(authority.getAuthority()))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User do not exist or already a admin");
        }
        List<Authority> authorities = new ArrayList<>();
        authorities.add(new Authority("EMPLOYEE"));
        authorities.add(new Authority("ADMIN"));
        user.get().setAuthorities(authorities);
        User savedUser = userRepository.save(user.get());

        return convertToUserResponse(savedUser);

    }

    @Transactional
    @Override
    public void deleteNonAdmin(long userId) {
        Optional<User> user= userRepository.findById(userId);

        if(user.isEmpty() || user.get().getAuthorities().stream().anyMatch(authority -> "ADMIN".equals(authority.getAuthority()))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User do not exist or already a admin");
        }
        userRepository.delete(user.get());
    }




        private UserResponse convertToUserResponse(User user) {
            return new UserResponse(
                    user.getId(),
                    user.getAuthorities().stream()
                            .map(auth -> (Authority) auth)
                            .toList(),
                    user.getFirstName() + " " + user.getLastName(),
                    user.getEmail()
            );
        }
}

