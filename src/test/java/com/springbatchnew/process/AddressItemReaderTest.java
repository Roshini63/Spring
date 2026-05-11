package com.springbatchnew.process;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressItemReaderTest {

    @Test
    void testLoadAddresses() {

        AddressItemReader reader = new AddressItemReader();

        // ✅ existing externalId from CSV
        AddressDto dto = reader.getByExternalId("S1");

        assertNotNull(dto);
        assertEquals("S1", dto.externalId());
        assertNotNull(dto.city());
    }

    @Test
    void testInvalidExternalId() {

        AddressItemReader reader = new AddressItemReader();

        AddressDto dto = reader.getByExternalId("INVALID");

        assertNull(dto); // ✅ should return null if not found
    }
}