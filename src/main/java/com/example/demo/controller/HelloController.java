package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserRequest;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class HelloController {

    private String defaultName="Guest";
    @GetMapping("/hello")
    public String hello(){
        return "Hello, "+this.defaultName;
    }
    
    @PostMapping("/user")
    public String postMethodName(@RequestBody Map<String,Object> body) {
        try{
            String name=(String) body.get("username");
            this.defaultName=name;
            return "Success";
        }catch(Exception e){
            return "Failed"+e.getMessage();
        }
    }   
}
