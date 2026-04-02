package com.forge.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class OntologyControllerTest {

    @Autowired private MockMvc mockMvc;

    @Test
    void listEntityTypes() throws Exception {
        mockMvc.perform(get("/api/ontology/types"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(5)));
    }

    @Test
    void getEntityTypeById() throws Exception {
        mockMvc.perform(get("/api/ontology/types/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Person"));
    }

    @Test
    void listRelationships() throws Exception {
        mockMvc.perform(get("/api/ontology/relationships"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(6)));
    }
}
