package com.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.dto.UserDTO;
import com.user.entity.User;
import com.user.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ===============================
    // CREATE
    // ===============================
    public User createUser(UserDTO dto) {

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists!");
        }

        if (userRepository.existsByMobile(dto.getMobile())) {
            throw new RuntimeException("Mobile already exists!");
        }

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setMobile(dto.getMobile());
        user.setGender(dto.getGender());

        return userRepository.save(user);
    }

    // ===============================
    // GET ALL
    // ===============================
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ===============================
    // GET BY ID
    // ===============================
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + id));
    }

    // ===============================
    // GET BY EMAIL
    // ===============================
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found with email: " + email));
    }

    // ===============================
    // UPDATE
    // ===============================
    public User updateUser(Long id, UserDTO dto) {

        User user = getUserById(id);

        // Email update + duplicate check
        if (dto.getUpdateEmail() != null && !dto.getUpdateEmail().isBlank()) {

            if (userRepository.existsByEmail(dto.getUpdateEmail())
                    && !user.getEmail().equals(dto.getUpdateEmail())) {
                throw new RuntimeException("Email already exists!");
            }

            user.setEmail(dto.getUpdateEmail());
        }

        // Mobile update + duplicate check
        if (dto.getUpdateMobile() != null && !dto.getUpdateMobile().isBlank()) {

            if (userRepository.existsByMobile(dto.getUpdateMobile())
                    && !user.getMobile().equals(dto.getUpdateMobile())) {
                throw new RuntimeException("Mobile already exists!");
            }

            user.setMobile(dto.getUpdateMobile());
        }

        return userRepository.save(user);
    }

    // ===============================
    // DELETE
    // ===============================
    public void deleteUser(Long id) {

        User user = getUserById(id); // reuse method
        userRepository.delete(user);
    }

    // ===============================
    // SEARCH
    // ===============================
    public List<User> searchUsers(String keyword) {
        return userRepository.searchByKeyword(keyword);
    }
}