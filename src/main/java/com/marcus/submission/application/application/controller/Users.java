package com.marcus.submission.application.application.controller;

import com.marcus.submission.application.application.Exception.UserNotFoundException;
import com.marcus.submission.application.application.Exception.UserHasBankAccountException;
import com.marcus.submission.application.application.model.CreateUserRequest;
import com.marcus.submission.application.application.model.UpdateUserRequest;
import com.marcus.submission.application.application.model.UserResponse;
import com.marcus.submission.application.application.repository.UserRepository;
import com.marcus.submission.application.application.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/v1/users")
public class Users {

    private final Logger logger = LoggerFactory.getLogger(Users.class);
    private final UserService userService;

    public Users(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest user) {
        try {
            UserResponse userResponse = userService.createUser(user);
            return ResponseEntity.ok().body(userResponse);

        } catch (Exception e) {
            logger.error("Something went wrong trying to create a user");
            return ResponseEntity.internalServerError().build();
        }
    }

    @PatchMapping("/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable("userId") long userId,
                                                   @RequestBody UpdateUserRequest user) {
        try {
            UserResponse userResponse = userService.updateUser(userId, user);
            return ResponseEntity.ok().body(userResponse);

        } catch (UserNotFoundException e) {
            logger.debug("unknown user id {}", userId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        } catch (Exception e) {
            logger.error("Something went wrong trying to create a user");
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable("userId") long userId) {
        try {
            userService.deleteUser(userId);
            return ResponseEntity.noContent().build();

        } catch (UserNotFoundException e) {

            logger.debug("unknown user id {}", userId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        } catch (UserHasBankAccountException e) {

            String msg = String.format("User with id %d has bank account.", userId);
            logger.debug(msg);
            return ResponseEntity.status(HttpStatus.CONFLICT).body(msg);
        } catch (Exception e) {

            logger.error("Something went wrong trying to delete user {}", userId);
            return ResponseEntity.internalServerError().build();
        }
    }
}
