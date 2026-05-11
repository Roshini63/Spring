package com.springbatchnew.process;

import com.springbatchnew.dto.StudentDto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentItemProcessorTest {

    @Mock
    private AddressItemReader addressReader;

    @InjectMocks
    private StudentItemProcessor processor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testProcess_shouldReturnStudentAddressDto() {

        // ✅ Arrange
        StudentDto input = new StudentDto("S1", "Ajay", "9876543210");

        AddressDto address = new AddressDto("S1", "MG Road", "Bangalore");

        when(addressReader.getByExternalId("S1")).thenReturn(address);

        // ✅ Act
        StudentAddressDto result = processor.process(input);

        // ✅ Assert
        assertNotNull(result);

        assertEquals("S1", result.student().externalId());
        assertEquals("Ajay", result.student().name());

        assertEquals("MG Road", result.address().street());
        assertEquals("Bangalore", result.address().city());

        // ✅ Verify interaction
        verify(addressReader, times(1))
                .getByExternalId("S1");
    }
}