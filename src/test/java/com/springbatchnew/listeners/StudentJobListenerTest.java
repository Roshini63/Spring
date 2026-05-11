package com.springbatchnew.listeners;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.batch.core.*;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.JobInstance;

import static org.junit.jupiter.api.Assertions.*;

class StudentJobListenerTest {

    private final StudentJobListener listener = new StudentJobListener();

    @Test
    void testBeforeJob() {

        JobExecution jobExecution = Mockito.mock(JobExecution.class);
        JobInstance jobInstance = Mockito.mock(JobInstance.class);

        Mockito.when(jobExecution.getJobInstance()).thenReturn(jobInstance);
        Mockito.when(jobInstance.getJobName()).thenReturn("studentJob");

        // ✅ Should run without error
        listener.beforeJob(jobExecution);
    }

    @Test
    void testAfterJobCompleted() {

        JobExecution jobExecution = Mockito.mock(JobExecution.class);

        Mockito.when(jobExecution.getStatus()).thenReturn(BatchStatus.COMPLETED);

        listener.afterJob(jobExecution);

        // ✅ No exception → success
        assertTrue(true);
    }

    @Test
    void testAfterJobFailed() {

        JobExecution jobExecution = Mockito.mock(JobExecution.class);

        Mockito.when(jobExecution.getStatus()).thenReturn(BatchStatus.FAILED);

        listener.afterJob(jobExecution);

        assertTrue(true);
    }
}