package com.cs4297.lab.controller;

import com.cs4297.lab.model.Message;
import com.cs4297.lab.service.HelloService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HelloController.class)
public class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private HelloService helloService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void getGreeting_shouldReturnHelloWorld() throws Exception {
        // Mock the service layer
        when(helloService.getHelloMessage()).thenReturn("Hello World");

        // Perform the GET request and assert the response
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello World"));
    }

    @Test
    public void createMessage_shouldReturnSavedMessage() throws Exception {
        // Create a message to send in the request
        Message messageToSave = new Message();
        messageToSave.setContent("Test message");

        // Create the expected message that the service will return
        Message savedMessage = new Message();
        savedMessage.setId(1L);
        savedMessage.setContent("Test message");

        // Mock the service layer
        when(helloService.saveMessage(any(Message.class))).thenReturn(savedMessage);

        // Perform the POST request and assert the response
        mockMvc.perform(post("/messages")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(messageToSave)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.content").value("Test message"));
    }
}

