package org.example.springbasics.controller;

import org.example.springbasics.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ControllerFieldInjectionTest {

    @Autowired
    private ApplicationContext context;

    @Test
    void bitBeanExistsAndInjectedIntoControllers() throws Exception {
        Object bitBean = context.getBean("bit");
        assertNotNull(bitBean, "Bean named 'bit' should exist in context");
        assertTrue(bitBean instanceof PaymentService, "Bean 'bit' should implement PaymentService");

        Class<?>[] controllers = new Class<?>[]{
                QualifiedPaymentController.class,
                OptimizedInjectionPaymentController.class,
                CustomQualifiedPaymentController.class
        };

        for (Class<?> ctrlClass : controllers) {
            Object ctrl = context.getBean(ctrlClass);
            assertNotNull(ctrl, "Controller bean not found: " + ctrlClass.getSimpleName());
            java.lang.reflect.Field field = ctrlClass.getDeclaredField("paymentService");
            field.setAccessible(true);
            Object injected = field.get(ctrl);
            assertSame(bitBean, injected, "Controller " + ctrlClass.getSimpleName() + " did not receive 'bit' bean");
        }

        // Ensure controllers that use BeanFactory / ObjectProvider exist and context has the bit bean
        assertNotNull(context.getBean(BeanFactoryPaymentController.class));
        assertNotNull(context.getBean(ObjectProviderPaymentController.class));
    }
}

