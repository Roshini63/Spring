package com.springbatchnew.listeners;

import com.springbatchnew.dto.StudentDto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentReadListenerTest {

    private final StudentReadListener listener = new StudentReadListener();

    @Test
    void testBeforeRead() {

        listener.beforeRead(); // ✅ just runs
        assertTrue(true);
    }

    @Test
    void testAfterRead() {

        StudentDto dto = new StudentDto("S1", "Ajay", "987");

        listener.afterRead(dto);

        assertTrue(true);
    }

    @Test
    void testOnReadError() {

        Exception ex = new RuntimeException("Read error");

        listener.onReadError(ex);

        assertTrue(true);
    }
}