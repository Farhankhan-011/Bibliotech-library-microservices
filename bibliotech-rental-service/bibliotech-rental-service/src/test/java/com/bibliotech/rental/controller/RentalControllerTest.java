package com.bibliotech.rental.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDate;
import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.bibliotech.rental.entity.Rental;
import com.bibliotech.rental.service.RentalService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(RentalController.class)
class RentalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RentalService rentalService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllRentals() throws Exception {
        Rental rental = new Rental(101L, 201L, LocalDate.now(), LocalDate.now().plusDays(14), null);
        rental.setId(1L);

        when(rentalService.getAllRentals()).thenReturn(Arrays.asList(rental));

        mockMvc.perform(get("/api/rentals"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].bookId").value(101));
    }

    @Test
    void testCreateRental() throws Exception {
        Rental rental = new Rental(101L, 201L, LocalDate.now(), LocalDate.now().plusDays(14), null);
        rental.setId(1L);

        when(rentalService.createRental(any(Rental.class))).thenReturn(rental);

        mockMvc.perform(post("/api/rentals")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(rental)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bookId").value(101));
    }
}
