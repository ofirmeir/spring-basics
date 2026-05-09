package org.example.springbasics.controller;

import org.example.springbasics.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = {QualifiedPaymentController.class, OptimizedInjectionPaymentController.class})
class QualifiedAndOptimizedWebMvcTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean(name = "bit")
    private PaymentService bitService;

    @Test
    void qualifiedController_usesBitBean() throws Exception {
        when(bitService.pay(eq(10), eq("bit"), eq("Alice"), eq("Bob"))).thenReturn("ok");

        String json = "{\"amount\":10,\"mode\":\"bit\",\"sender\":\"Alice\",\"receiver\":\"Bob\"}";

        mvc.perform(post("/v1/api/qualified/pay")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("ok"));
    }

    @Test
    void optimizedController_usesBitBean() throws Exception {
        when(bitService.pay(eq(25), eq("bit"), eq("Carol"), eq("Dave"))).thenReturn("done");

        String json = "{\"amount\":25,\"mode\":\"bit\",\"sender\":\"Carol\",\"receiver\":\"Dave\"}";

        mvc.perform(post("/v1/api/optimized/pay")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("done"));
    }
}

