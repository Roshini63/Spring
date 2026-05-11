package com.springbatchnew.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResourceNotFoundExceptionTest {

    @Test
    void testExceptionMessage() {

        // ✅ Arrange
        String message = "Student not found";

        // ✅ Act
        ResourceNotFoundException exception =
                new ResourceNotFoundException(message);

        // ✅ Assert
        assertEquals(message, exception.getMessage());
    }

    @Test
    void testExceptionIsRuntimeException() {

        ResourceNotFoundException exception =
                new ResourceNotFoundException("Error occurred");

        // ✅ Verify it is instance of RuntimeException
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void testThrowException() {

        // ✅ Assert throwing behavior
        RuntimeException thrown = assertThrows(
                ResourceNotFoundException.class,
                () -> {
                    throw new ResourceNotFoundException("Not found");
                }
        );

        assertEquals("Not found", thrown.getMessage());
    }
}