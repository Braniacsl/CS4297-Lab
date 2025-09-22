package com.cs4297.lab.service;

import com.cs4297.lab.model.Message;
import com.cs4297.lab.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HelloService {

    private final MessageRepository messageRepository;

    @Autowired
    public HelloService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    /**
     * Returns a simple, static greeting message.
     * @return The string "Hello World".
     */
    public String getHelloMessage() {
        return "Hello World";
    }

    /**
     * Saves a new message to db
     * @param message The message entity to save.
     * @return The saved entity, which will include the auto-generated ID.
     */
    public Message saveMessage(Message message) {
        return messageRepository.save(message);
    }
}

