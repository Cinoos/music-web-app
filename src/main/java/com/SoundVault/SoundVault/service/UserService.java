package com.SoundVault.SoundVault.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.SoundVault.SoundVault.model.Role;
import com.SoundVault.SoundVault.model.User;
import com.SoundVault.SoundVault.repo.UserRepository;

@Service
public class UserService {

        @Autowired 
        private  UserRepository userRepository;

        @Autowired
        private PasswordEncoder passwordEncoder;

    public User registerUser(User user) {

    // Check if already registered
    if (userRepository.existsByEmail(user.getEmail())) {
        throw new IllegalArgumentException("Email is already registered.");
    }
    //set role
    user.setRole(Role.CUSTOMER);
    //encdoe 
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    //save 
    return userRepository.save(user);
}
    
}
