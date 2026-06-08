package com.smartad.backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class DetectionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createAndListEvents() throws Exception {
        String body = "{\"videoName\": \"sample_local.mp4\", \"timestamp\": \"00:00:05\", \"changeValue\": 12345678}";

        mockMvc.perform(post("/api/detections")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.videoName").value("sample_local.mp4"));

        mockMvc.perform(get("/api/detections?videoName=sample"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].videoName").value("sample_local.mp4"));
    }

    @Test
    void rejectInvalidEventPayload() throws Exception {
        String invalidBody = "{\"videoName\": \"\", \"timestamp\": \"bad-time\", \"changeValue\": -1}";

        mockMvc.perform(post("/api/detections")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.videoName").exists())
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.changeValue").exists());
    }
}
