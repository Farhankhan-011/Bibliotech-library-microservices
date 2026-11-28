package com.bibliotech.fine.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.bibliotech.fine.entity.Fine;
import com.bibliotech.fine.service.FineService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(FineController.class)
class FineControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FineService fineService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllFines() throws Exception {
        Fine fine = new Fine();
        fine.setId(1L);
        fine.setPaid(false);

        when(fineService.getAllFines()).thenReturn(Arrays.asList(fine));

        mockMvc.perform(get("/api/fines"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].paid").value(false));
    }

    @Test
    void testCreateFine() throws Exception {
        Fine fine = new Fine();
        fine.setId(1L);
        fine.setPaid(false);

        when(fineService.createFine(any(Fine.class))).thenReturn(fine);

        mockMvc.perform(post("/api/fines")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(fine)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paid").value(false));
    }
}
