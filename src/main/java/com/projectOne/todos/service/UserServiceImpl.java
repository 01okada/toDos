package com.projectOne.todos.service;



import com.projectOne.todos.entity.Authority;
import com.projectOne.todos.entity.User;
import com.projectOne.todos.repository.UserRepository;
import com.projectOne.todos.request.PasswordUpdateRequest;
import com.projectOne.todos.response.UserResponse;
import com.projectOne.todos.util.FindAuthenticatedUser;
import org.springframework.http.HttpStatus;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final FindAuthenticatedUser findAuthenticatedUser;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, FindAuthenticatedUser findAuthenticatedUser, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.findAuthenticatedUser = findAuthenticatedUser;
        this.passwordEncoder = passwordEncoder;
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

    @Transactional
    @Override
    public void updatePassword(PasswordUpdateRequest passwordUpdateRequest) {
        User user = findAuthenticatedUser.getAuthenticateduser();

        if(!isOldPasswordCorrect(user.getPassword(), passwordUpdateRequest.getOldPassword())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Current password is incorrect");
        }

        if (!isNewPasswordSame(passwordUpdateRequest.getNewPassword(), passwordUpdateRequest.getNewPassword2())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "New password do not match");
        }
        if (!isNewPasswordDifferent(passwordUpdateRequest.getOldPassword(), passwordUpdateRequest.getNewPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "New password must be different from old password");
        }
            user.setPassword(passwordEncoder.encode(passwordUpdateRequest.getNewPassword()));
            userRepository.save(user);

    }

    private boolean isOldPasswordCorrect(String currentPassword, String oldPassword){
        return passwordEncoder.matches(oldPassword, currentPassword);
    }

    private boolean isNewPasswordSame(String newPassword, String NewPasswordConfirmation){
        return newPassword.equals(NewPasswordConfirmation);
    }

    private boolean isNewPasswordDifferent(String oldPassword, String NewPassword){
        return !oldPassword.equals(NewPassword);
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
