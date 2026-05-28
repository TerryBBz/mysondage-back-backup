package com.terrybouleau.mysondage_back.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class SondageControllerIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void creer_un_sondage_et_le_retrouver() throws Exception {
        mockMvc.perform(post("/api/sondages")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Sondage intégration\",\"description\":\"Test\"}"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/sondages"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Sondage intégration"));
    }
}
