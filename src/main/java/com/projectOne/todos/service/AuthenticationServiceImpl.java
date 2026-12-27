package com.projectOne.todos.service;

import com.projectOne.todos.entity.Authority;
import com.projectOne.todos.entity.User;
import com.projectOne.todos.repository.UserRepository;
import com.projectOne.todos.request.RegisterRequest;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class AuthenticationServiceImpl implements AuthenticationService{

     private final UserRepository userRepository;
     private final PasswordEncoder passwordEncoder;

    public AuthenticationServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    @Override
    public void register(RegisterRequest input) throws Exception {

        if (isEmailTaken(input.getEmail())){
            throw new Exception("email already taken");
        }

        User user= buildNewUser(input);
        userRepository.save(user);
    }

    private boolean isEmailTaken(String email){
        return userRepository.findByEmail(email).isPresent();
    }


    private User buildNewUser(RegisterRequest input){
        User user = new User();
        user.setId(0);
        user.getFirstName(input.getFirstName());
        user.getLastName(input.getLastName());
        user.getEmail(input.getEmail());
        user.setPassword(passwordEncoder.encode(input.getPassword()));
        user.setAuthorities(initialAuthority());
        return user;
    }

    private List<Authority> initialAuthority(){
       boolean isFirstUser = userRepository.count() == 0;
       List<Authority> authorities = new ArrayList<>();
       authorities.add(new Authority("EMPLOYEE"));
       if (isFirstUser){
           authorities.add(new Authority("ADMIN"));
       }
       return authorities;
    }
}
