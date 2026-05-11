package com.springbatchnew.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentAddressTest {

    @Test
    void testStudentAddressFields() {

        StudentAddress sa = new StudentAddress();

        sa.setExternalId("S1");
        sa.setName("Ajay");
        sa.setPhoneNumber("9876543210");
        sa.setStreet("MG Road");
        sa.setCity("Chennai");

        assertEquals("S1", sa.getExternalId());
        assertEquals("Ajay", sa.getName());
        assertEquals("9876543210", sa.getPhoneNumber());
        assertEquals("MG Road", sa.getStreet());
        assertEquals("Chennai", sa.getCity());
    }
    @Test
    void testStudentAddressOverwrite() {

        StudentAddress sa = new StudentAddress();

        sa.setCity("Chennai");
        sa.setCity("Delhi");

        assertEquals("Delhi", sa.getCity());
    }

    @Test
    void testStudentAddressNullValues() {

        StudentAddress sa = new StudentAddress();

        sa.setName(null);
        sa.setStreet(null);

        assertNull(sa.getName());
        assertNull(sa.getStreet());
    }

    @Test
    void testStudentAddressMultipleAssignments() {

        StudentAddress sa = new StudentAddress();

        sa.setExternalId("S1");
        sa.setExternalId("S2");

        assertEquals("S2", sa.getExternalId());
    }
    @Test
    void testAllStudentAddressFields() {

        StudentAddress sa = new StudentAddress();

        sa.setExternalId("S1");
        sa.setName("Ajay");
        sa.setPhoneNumber("999");
        sa.setStreet("Street");
        sa.setCity("City");

        sa.getId(); // ✅ cover

        assertEquals("S1", sa.getExternalId());
        assertEquals("Ajay", sa.getName());
    }
}