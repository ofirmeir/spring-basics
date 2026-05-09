package org.example.springbasics.controller;

import org.example.springbasics.service.PaymentService;
import org.example.springbasics.service.PaymentType;
import org.example.springbasics.service.CustomPaymentQualifier;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomQualifiedPaymentController.class)
@ContextConfiguration(classes = {CustomQualifiedWebMvcTest.TestConfig.class, CustomQualifiedPaymentController.class})
class CustomQualifiedWebMvcTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private PaymentService bitService;

    @Configuration
    static class TestConfig {
        @Bean("bit")
        @CustomPaymentQualifier(PaymentType.BIT)
        @Primary
        public PaymentService bitPaymentService() {
            return Mockito.mock(PaymentService.class);
        }
    }

    @Test
    void customQualifiedController_usesBitBean() throws Exception {
        when(bitService.pay(eq(5), eq("bit"), eq("Eve"), eq("Frank"))).thenReturn("yay");

        String json = "{\"amount\":5,\"mode\":\"bit\",\"sender\":\"Eve\",\"receiver\":\"Frank\"}";

        mvc.perform(post("/v1/api/custom/pay")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("yay"));
    }
}

