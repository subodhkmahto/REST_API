package com.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.user.dto.UserDTO;
import com.user.dto.ValidationGroups;
import com.user.entity.User;
import com.user.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // CREATE 
    // POST /api/users
    @PostMapping
    public ResponseEntity<User> createUser(
            @Validated(ValidationGroups.Create.class)
            @RequestBody UserDTO dto) {

        User saved = userService.createUser(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    // GET ALL 
    // GET /api/users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {

        return ResponseEntity
                .ok(userService.getAllUsers());
    }

    // ── GET BY ID 
    // GET /api/users/1
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(
            @PathVariable Long id) {

        return ResponseEntity
                .ok(userService.getUserById(id));
    }

    // ── UPDATE ───────────────────────────
    // PUT /api/users/1
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @Validated(ValidationGroups.Update.class)
            @RequestBody UserDTO dto) {

        return ResponseEntity
                .ok(userService.updateUser(id, dto));
    }

 
    // ── DELETE ───────────────────────────
    // DELETE /api/users/1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id) {

        userService.deleteUser(id);
        return ResponseEntity
                .ok("User deleted successfully!");
    }

    // ── SEARCH ───────────────────────────
    // GET /api/users/search?keyword=rahul
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(
            @RequestParam String keyword) {

        return ResponseEntity
                .ok(userService.searchUsers(keyword));
    }
}