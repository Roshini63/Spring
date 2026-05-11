package com.springbatchnew.listeners;

import org.junit.jupiter.api.Test;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.step.StepExecution;

import static org.junit.jupiter.api.Assertions.*;

class StudentStepListenerTest {

    private final StudentStepListener listener = new StudentStepListener();

    @Test
    void testBeforeStep() {

        StepExecution stepExecution = new StepExecution("loadStudentStep", null);

        // ✅ just execute
        listener.beforeStep(stepExecution);

        // ✅ no exception = pass
        assertTrue(true);
    }

    @Test
    void testAfterStep() {

        StepExecution stepExecution = new StepExecution("loadStudentStep", null);

        // ✅ set values manually
        stepExecution.setReadCount(4);
        stepExecution.setWriteCount(4);
        stepExecution.setCommitCount(1);
        stepExecution.setExitStatus(ExitStatus.COMPLETED);

        ExitStatus result = listener.afterStep(stepExecution);

        assertEquals(ExitStatus.COMPLETED, result);
    }

    @Test
    void testAfterStepFailed() {

        StepExecution stepExecution = new StepExecution("loadStudentStep", null);

        stepExecution.setExitStatus(ExitStatus.FAILED);

        ExitStatus result = listener.afterStep(stepExecution);

        assertEquals(ExitStatus.FAILED, result);
    }
}