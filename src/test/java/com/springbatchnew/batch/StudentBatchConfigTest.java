

package com.springbatchnew.batch;

import com.springbatchnew.dto.StudentDto;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.transaction.PlatformTransactionManager;

import static org.junit.jupiter.api.Assertions.*;

class StudentBatchConfigTest {

    @InjectMocks
    private StudentBatchConfig config;

    @Mock
    private JobRepository jobRepository;

    @Mock
    private PlatformTransactionManager transactionManager;

    @Mock
    private ItemReader<StudentDto> reader;

    @Mock
    private ItemProcessor<StudentDto, StudentAddressDto> processor;

    @Mock
    private ItemWriter<StudentAddressDto> writer;

    @Mock
    private StudentStepListener stepListener;

    @Mock
    private StudentReadListener readListener;

    @Mock
    private StudentWriterListener writerListener;

    @Mock
    private StudentJobListener jobListener;

    public StudentBatchConfigTest() {
        MockitoAnnotations.openMocks(this);
    }

    // ✅ TEST STEP BEAN CREATION
    @Test
    void testLoadStudentStepBean() {

        Step step = config.loadStudentStep(
                jobRepository,
                transactionManager,
                reader,
                processor,
                writer,
                stepListener,
                readListener,
                writerListener
        );

        assertNotNull(step);
        assertEquals("loadStudentStep", step.getName());
    }

    // ✅ TEST JOB BEAN CREATION
    @Test
    void testStudentJobBean() {

        Step step = config.loadStudentStep(
                jobRepository,
                transactionManager,
                reader,
                processor,
                writer,
                stepListener,
                readListener,
                writerListener
        );

        Job job = config.studentJob(
                jobRepository,
                step,
                jobListener
        );

        assertNotNull(job);
        assertEquals("studentJob", job.getName());
    }
}
