package com.klu.springmvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockitoBean;

import org.springframework.test.web.servlet.MockMvc;

import com.klu.springmvc.controller.MS1Controller;
import com.klu.springmvc.service.UserService;

import static org.mockito.Mockito.*;

class MS1ControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    void testHome() throws Exception {
        when(userService.signinService(any())).thenReturn("success");
        mockMvc.perform(get("/ms1"))
                .andExpect(status().isOk())
                .andExpect(content().string("MS 1.1 Service is running successfully!"));
    }

    @Test
    void testAdd() throws Exception {
        when(userService.signinService(any())).thenReturn("success");
        mockMvc.perform(get("/ms1/add")
                .param("a", "6")
                .param("b", "10"))
        .andExpect(status().isOk())
        .andExpect(content().string("MS 1.1 - Addition = 16"));
}
