package com.cs4297.lab.controller;

import com.cs4297.lab.model.Message;
import com.cs4297.lab.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    private final HelloService helloService;

    @Autowired
    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    /**
     * A simple GET endpoint that returns a message
     * @return "Hello World"
     */
    @GetMapping("/hello")
    public String getGreeting() {
        return helloService.getHelloMessage();
    }

    /**
     * A POST endpoint that saves a message to db
     * @param message The message object from the request body.
     * @return The saved message entity with its new ID, and a 201 Created status.
     */
    @PostMapping("/messages")
    public ResponseEntity<Message> createMessage(@RequestBody Message message) {
        Message savedMessage = helloService.saveMessage(message);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMessage);
    }
}

