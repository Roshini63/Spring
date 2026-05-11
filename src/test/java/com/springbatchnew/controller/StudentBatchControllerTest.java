package com.springbatchnew.controller;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.batch.core.launch.JobOperator;

import java.util.Properties;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class StudentBatchControllerTest {

    @Mock
    private JobOperator jobOperator;

    @InjectMocks
    private StudentBatchController controller;

    public StudentBatchControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRunEndpoint() throws Exception {

        // ✅ mock response
        when(jobOperator.start(eq("studentJob"), any(Properties.class)))
                .thenReturn(1L);

        // ✅ call controller
        String result = controller.run();

        // ✅ verify
        verify(jobOperator, times(1))
                .start(eq("studentJob"), any(Properties.class));

        assertTrue(result.contains("✅ Job started with executionId = 1"));
    }
}