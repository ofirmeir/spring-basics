package org.example.springbasics.controller;

import org.example.springbasics.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PaymentController.class)
class PaymentControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean(name = "bit")
    private PaymentService bitService;

    @Test
    void pay_validInput_returns200AndJsonMessage() throws Exception {
        when(bitService.pay(eq(100), eq("bit"), eq("Alice"), eq("Bob")))
                .thenReturn("ok");

        String json = "{\"amount\":100,\"mode\":\"bit\",\"sender\":\"Alice\",\"receiver\":\"Bob\"}";

        mvc.perform(post("/v1/api/pay")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("ok"));
    }

    @Test
    void pay_negativeAmount_returns422AndErrorJson() throws Exception {
        doThrow(new IllegalArgumentException("Amount must be greater than zero."))
                .when(bitService).pay(anyInt(), eq("bit"), eq("Alice"), eq("Bob"));

        String json = "{\"amount\":-1,\"mode\":\"bit\",\"sender\":\"Alice\",\"receiver\":\"Bob\"}";

        mvc.perform(post("/v1/api/pay")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.message").value("Amount must be greater than zero."));
    }

    @Test
    void pay_unsupportedMode_returns422AndErrorJson() throws Exception {
        String json = "{\"amount\":10,\"mode\":\"cash\",\"sender\":\"Alice\",\"receiver\":\"Bob\"}";

        mvc.perform(post("/v1/api/pay")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.message").value("Unsupported payment mode: cash"));
    }
}

