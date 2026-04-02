package com.forge.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.forge.dto.AuthRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class DataSourceControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    private String token;

    @BeforeEach
    void setUp() throws Exception {
        MvcResult result = mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new AuthRequest("admin", "admin"))))
                .andReturn();
        var json = objectMapper.readTree(result.getResponse().getContentAsString());
        token = json.get("token").asText();
    }

    @Test
    void listDataSources() throws Exception {
        mockMvc.perform(get("/api/datasources"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));
    }

    @Test
    void getDataSourceById() throws Exception {
        mockMvc.perform(get("/api/datasources/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Operations Database"));
    }

    @Test
    void createDataSourceRequiresAuth() throws Exception {
        mockMvc.perform(post("/api/datasources")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"New DS\",\"sourceType\":\"API\",\"connectionConfig\":\"{}\"}"))
                .andExpect(status().isForbidden());
    }
}
