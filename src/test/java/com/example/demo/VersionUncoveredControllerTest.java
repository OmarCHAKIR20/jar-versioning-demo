package com.example.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Web-slice test for {@link VersionUncoveredController}.
 * Loads only this controller, so it runs fast.
 */
@WebMvcTest(VersionUncoveredController.class)
class VersionUncoveredControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void uncovered_test_endpoint_returns_greeting_as_json() throws Exception {
        mockMvc.perform(get("/uncovered-test"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello from jar-versioning-demo"))
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void root_endpoint_is_not_handled_by_this_controller() throws Exception {
        // "/" belongs to VersionController, which this test slice does not load
        mockMvc.perform(get("/"))
                .andExpect(status().isNotFound());
    }
}
