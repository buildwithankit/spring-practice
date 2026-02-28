package com.example.serviceA.controller;

import com.example.serviceA.dto.UserRequest;
import com.example.serviceA.dto.UserResponse;
import com.example.serviceA.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUser(){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUser());
    }

    @GetMapping
    public ResponseEntity<Page<UserResponse>> getAllUser(Pageable pageable){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUser(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<UserResponse>> getAllUserById(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUserById(id));
    }

    @PostMapping
    public ResponseEntity<UserResponse> saveUser(@RequestBody UserRequest userRequest){
        UserResponse response = userService.saveUser(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id){
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable String id,
                                                   @RequestBody @Valid UserRequest request){
        UserResponse response = userService.updateUser(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping
    public ResponseEntity<UserResponse> patchUser(@PathVariable Long id, @RequestBody Map<String, Object> updates) {

        UserResponse updatedUser = userService.patchUser(id, updates);
        return ResponseEntity.status(HttpStatus.OK).body(updatedUser);
    }

}
