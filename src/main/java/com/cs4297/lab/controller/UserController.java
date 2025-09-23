package com.cs4297.lab.controller;

import java.util.List;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PatchExchange;

import com.cs4297.lab.repository.UserRepository;
import com.cs4297.lab.service.UserService;

@RestController
@RequestMapping("api/users")
public class UserController {
//    @Autowired
//    private UserService userService;
//
//    @GetMapping
//    public List<UserRepository> getAllUsers(){
//        return userService.getAllUsers();
//
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<UserRepository> getUserById(@PathVariable Long id){
//        return userService.getUserById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//
//    }
//
//    @PostMapping
//    public User createUser(@RequestBody User user){
//        return userService.createUser(user);
//    }
//
//
//
//    @PutMapping("/{id}")
//    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User userDetails){
//        return userService.updateUser(id, userDetails)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
//        if(userService.deleteUser(id)){
//            return ResponseEntity.noContent().build();
//        }else{
//            return ResponseEntity.notFound().build();
//        }
//    }
}