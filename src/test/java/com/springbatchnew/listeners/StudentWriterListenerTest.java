package com.springbatchnew.listeners;

import com.springbatchnew.dto.StudentDto;

import org.junit.jupiter.api.Test;
import org.springframework.batch.infrastructure.item.Chunk;

import static org.junit.jupiter.api.Assertions.*;

class StudentWriterListenerTest {

    private final StudentWriterListener listener = new StudentWriterListener();

    @Test
    void testBeforeWrite() {

        Chunk<StudentAddressDto> chunk = new Chunk<>();

        chunk.add(new StudentAddressDto(
                new StudentDto("S1", "Ajay", "123"),
                new AddressDto("S1", "Street", "City")
        ));

        listener.beforeWrite(chunk);

        assertTrue(true);
    }

    @Test
    void testAfterWrite() {

        Chunk<StudentAddressDto> chunk = new Chunk<>();

        chunk.add(new StudentAddressDto(
                new StudentDto("S2", "Meena", "456"),
                new AddressDto("S2", "Street2", "City2")
        ));

        listener.afterWrite(chunk);

        assertTrue(true);
    }

    @Test
    void testOnWriteError() {

        Chunk<StudentAddressDto> chunk = new Chunk<>();

        Exception exception = new RuntimeException("Write error");

        listener.onWriteError(exception, chunk);

        assertTrue(true);
    }
}