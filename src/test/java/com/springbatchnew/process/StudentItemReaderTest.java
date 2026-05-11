package com.springbatchnew.process;

import com.springbatchnew.dto.StudentDto;
import org.junit.jupiter.api.Test;
import org.springframework.batch.infrastructure.item.ExecutionContext;

import static org.junit.jupiter.api.Assertions.*;

class StudentItemReaderTest {

    @Test
    void testReadStudents() throws Exception {

        StudentItemReader reader = new StudentItemReader();

        ExecutionContext context = new ExecutionContext();

        reader.open(context);

        StudentDto dto1 = reader.read();
        StudentDto dto2 = reader.read();
        StudentDto dto3 = reader.read();

        assertNotNull(dto1);
        assertNotNull(dto2);
        assertNotNull(dto3);

        assertNotNull(dto1.externalId());
        assertNotNull(dto2.name());

        reader.close();
    }

    @Test
    void testReadUntilEnd() throws Exception {

        StudentItemReader reader = new StudentItemReader();

        ExecutionContext context = new ExecutionContext();
        reader.open(context);

        StudentDto dto;
        int count = 0;

        while ((dto = reader.read()) != null) {
            count++;
        }

        assertTrue(count > 0); // ✅ ensure data is read

        reader.close();
    }
}