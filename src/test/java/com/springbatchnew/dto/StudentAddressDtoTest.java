package com.springbatchnew.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentAddressDtoTest {

    @Test
    void testStudentAddressDtoCreation() {

        StudentDto student = new StudentDto("S1", "Ajay", "9876543210");
        AddressDto address = new AddressDto("S1", "MG Road", "Chennai");

        StudentAddressDto dto = new StudentAddressDto(student, address);

        assertNotNull(dto.student());
        assertNotNull(dto.address());

        assertEquals("Ajay", dto.student().name());
        assertEquals("MG Road", dto.address().street());
    }

    @Test
    void testStudentAddressDtoEquality() {

        StudentDto student = new StudentDto("S1", "Ajay", "987");
        AddressDto address = new AddressDto("S1", "Street", "City");

        StudentAddressDto dto1 = new StudentAddressDto(student, address);
        StudentAddressDto dto2 = new StudentAddressDto(student, address);

        assertEquals(dto1, dto2);
    }
}