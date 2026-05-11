package com.springbatchnew.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentDtoTest {

    @Test
    void testStudentDtoCreation() {

        StudentDto dto = new StudentDto("S1", "Ajay", "9876543210");

        assertEquals("S1", dto.externalId());
        assertEquals("Ajay", dto.name());
        assertEquals("9876543210", dto.phoneNumber());
    }

    @Test
    void testStudentDtoEquality() {

        StudentDto dto1 = new StudentDto("S1", "Ajay", "987");
        StudentDto dto2 = new StudentDto("S1", "Ajay", "987");

        assertEquals(dto1, dto2);
    }

    @Test
    void testStudentDtoNotEqual() {

        StudentDto dto1 = new StudentDto("S1", "Ajay", "987");
        StudentDto dto2 = new StudentDto("S2", "Meena", "999");

        assertNotEquals(dto1, dto2);
    }
}