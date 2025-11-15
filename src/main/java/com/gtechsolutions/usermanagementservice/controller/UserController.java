package com.gtechsolutions.usermanagementservice.controller;
import com.gtechsolutions.usermanagementservice.dtos.UserDTO;
import com.gtechsolutions.usermanagementservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/users/")
@RequiredArgsConstructor
@RefreshScope
public class UserController {
    private final UserService userService;

    @PostMapping("create-user")
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO){
        Optional<UserDTO> createdUser = userService.createUser(userDTO);
        return createdUser.map(user -> new ResponseEntity<>(user, HttpStatus.CREATED))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.BAD_REQUEST));
    }

    @PostMapping ("update-user/{userId}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable String userId, @RequestBody UserDTO userDTO){
        Optional<UserDTO> updatedUser = userService.updateUser(userId, userDTO);
        return updatedUser.map(user -> new ResponseEntity<>(user, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("")
    public ResponseEntity<List<UserDTO>> retrieveUsers(){
        List<UserDTO> users = userService.fetchUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("{userId}")
    public ResponseEntity<UserDTO> retrieveUser(@PathVariable String userId){
        return userService.fetchUser(userId)
                .map(userDTO -> new ResponseEntity<>(userDTO, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
