package com.mycompany.app;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class HelloControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void helloDefaultName() throws Exception {
        mvc.perform(get("/api/hello"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.message").value("Hello, World!"));
    }

    @Test
    void helloWithName() throws Exception {
        mvc.perform(get("/api/hello").param("name", "Thang"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.message").value("Hello, Thang!"));
    }

    @Test
    void addEndpoint() throws Exception {
        mvc.perform(get("/api/add").param("a", "2").param("b", "3"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.result").value(5));
    }

    @Test
    void healthIsUp() throws Exception {
        mvc.perform(get("/actuator/health"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.status").value("UP"));
    }
}
