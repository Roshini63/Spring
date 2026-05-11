
package com.springbatchnew.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressDtoTest {

    @Test
    void testAddressDtoCreation() {

        AddressDto dto = new AddressDto("S1", "MG Road", "Chennai");

        assertEquals("S1", dto.externalId());
        assertEquals("MG Road", dto.street());
        assertEquals("Chennai", dto.city());
    }

    @Test
    void testAddressDtoEquality() {

        AddressDto dto1 = new AddressDto("S1", "Street", "City");
        AddressDto dto2 = new AddressDto("S1", "Street", "City");

        assertEquals(dto1, dto2);
    }
}