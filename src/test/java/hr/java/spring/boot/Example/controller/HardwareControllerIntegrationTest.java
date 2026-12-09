package hr.java.spring.boot.Example.controller;

import hr.java.spring.boot.Example.service.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class HardwareControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtService jwtService;

    private String token;

    @BeforeEach
    void setUp() {
        token = jwtService.generateToken("admin");
    }

    @Test
    void testGetAll() throws Exception {
        mockMvc.perform(get("/hardware")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("GPU"));
    }

    @Test
    void testGetByCode() throws Exception {
        mockMvc.perform(get("/hardware/2")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.name").value("CPU"))
                .andExpect(jsonPath("$.price").value(80));
    }

    @Test
    void testSaveHardware() throws Exception {
        String newHardwareJson = """
                {
                    "name": "SSD",
                    "price": 120,
                    "typeId": 3
                }
                """;

        mockMvc.perform(post("/hardware/new")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newHardwareJson))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("SSD"))
                .andExpect(jsonPath("$.price").value(120))
                .andExpect(jsonPath("$.typeId").value(3));
    }

    @Test
    void testUpdateHardware() throws Exception {
        String updateJson = """
                {
                    "name": "GPU Pro",
                    "price": 150,
                    "typeId": 1
                }
                """;

        mockMvc.perform(put("/hardware/1")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("GPU Pro"))
                .andExpect(jsonPath("$.price").value(150));

        // check that the change is really in the database
        mockMvc.perform(get("/hardware/1")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("GPU Pro"))
                .andExpect(jsonPath("$.price").value(150));
    }

    @Test
    void testDeleteHardware() throws Exception {
        mockMvc.perform(delete("/hardware/3")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());

        // check that the hardware is really gone
        mockMvc.perform(get("/hardware/3")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound());
    }
}