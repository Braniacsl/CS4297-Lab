package com.cs4297.lab.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

//import com.cs4297.lab.model.User;
import com.cs4297.lab.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.eq;

import java.util.Arrays;
import java.util.Optional;

@WebMvcTest(UserController.class)
public class UserControllerTest {
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private UserService userService;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    private User user1;
//    private User user2;
//
//    @BeforeEach
//    void setup(){
//        user1=new User();
//        user1.setId(3L);
//        user1.setUsername("Test User 1");
//        user1.setPassword("12345678");
//
//        user2=new User();
//        user2.setId(4L);
//        user2.setUsername("Test User 2");
//        user2.setPassword("87654321");
//    }
//
//    @Test
//    public void shouldFetchAllUsers() throws Exception{
//        given(userService.getAllUsers()).willReturn(Arrays.asList(user1,user2));
//
//        mockMvc.perform(get("/api/users"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.size()", is(2)))
//                .andExpect(jsonPath("$[0].username", is("Test User 1")));
//    }
//
//    @Test
//    public void shouldFetchUserById() throws Exception{
//        given(userService.getUserById(1L)).willReturn(Optional.of(user1));
//
//        mockMvc.perform(get("/api/users/1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.username", is("Test User 1")));
//    }
//
//
//
//    @Test
//    public void shouldReturnNotFoundForInvalidUser() throws Exception{
//        given(userService.getUserById(99L)).willReturn(Optional.empty());
//
//        mockMvc.perform(get("/api/users/99"))
//                .andExpect(status().isNotFound());
//    }
//
//    @Test
//    public void shouldCreateUser() throws Exception{
//        given(userService.createUser(any(User.class))).willReturn(user1);
//
//        mockMvc.perform(post("/api/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(user1)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.username", is("Test User 1")));
//    }
//
//    @Test
//    public void shouldUpdateUser() throws Exception{
//        User updatedUser=new User();
//        updatedUser.setUsername("Updated User");
//        updatedUser.setPassword("11223344");
//
//        given(userService.updateUser(eq(1L), any(User.class))).willReturn(Optional.of(updatedUser));
//
//        mockMvc.perform(put("/api/users/1")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(updatedUser)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.username", is("Updated User")));
//    }
//
//    @Test
//    public void shouldDeleteUser() throws Exception{
//        given(userService.deleteUser(1L)).willReturn(true);
//
//        mockMvc.perform(delete("/api/users/1"))
//                .andExpect(status().isNoContent());
//    }
}