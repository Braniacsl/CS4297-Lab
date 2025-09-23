package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }

    public User createUser(User user){
        return userRepository.save(user);
    }

    public Optional<User> updateUser(Long id,User userDetail){
        return userRepository.findById(id)
            .map(user->{
                user.setUsername(userDetail.getUsername());
                return userRepository.save(user);
            });
    }

    public boolean deleteUser(Long id){
        return userRepository.findById(id)
        .map(user->{
            userRepository.delete(user);
            return true;
        }).orElse(false);
    }
}
