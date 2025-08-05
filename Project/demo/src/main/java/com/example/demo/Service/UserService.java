package com.example.demo.Service;

import com.example.demo.Entitty.User;
import com.example.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }
    
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public User createUser(User user) {
    // Example implementation, adjust as needed
    return userRepository.save(user);
}

   public User updateUser(Long id, User updatedUser) {
    return userRepository.findById(id).map(user -> {
        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setPasswordHash(updatedUser.getPasswordHash());
        user.setRole(updatedUser.getRole());
        return userRepository.save(user);
    }).orElse(null);
}
}