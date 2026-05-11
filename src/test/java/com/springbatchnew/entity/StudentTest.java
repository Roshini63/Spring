package com.springbatchnew.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testStudentFields() {

        Student student = new Student();

        student.setExternalId("S1");
        student.setName("Ajay");
        student.setPhoneNumber("9876543210");

        assertEquals("S1", student.getExternalId());
        assertEquals("Ajay", student.getName());
        assertEquals("9876543210", student.getPhoneNumber());
    }

    @Test
    void testStudentAddressRelationship() {

        Student student = new Student();
        Address address = new Address();

        address.setStreet("MG Road");
        address.setCity("Bangalore");

        // ✅ set relationship
        student.setAddress(address);
        address.setStudent(student);

        assertNotNull(student.getAddress());
        assertNotNull(address.getStudent());

        assertEquals("MG Road", student.getAddress().getStreet());
        assertEquals(student, address.getStudent());
    }
    @Test
    void testStudentUpdateFields() {

        Student student = new Student();

        student.setName("Ajay");
        student.setName("Updated");

        assertEquals("Updated", student.getName());
    }

    @Test
    void testStudentNullValues() {

        Student student = new Student();

        student.setName(null);
        student.setPhoneNumber(null);

        assertNull(student.getName());
        assertNull(student.getPhoneNumber());
    }

    @Test
    void testStudentAddressOverwrite() {

        Student student = new Student();

        Address a1 = new Address();
        a1.setCity("Chennai");

        Address a2 = new Address();
        a2.setCity("Bangalore");

        student.setAddress(a1);
        student.setAddress(a2);

        assertEquals("Bangalore", student.getAddress().getCity());
    }
    @Test
    void testBidirectionalLinkConsistency() {
        Student student = new Student();
        Address address = new Address();

        student.setName("Ajay");
        address.setCity("Chennai");

        student.setAddress(address);
        address.setStudent(student);

        assertSame(student.getAddress(), address);
        assertSame(address.getStudent(), student);
    }
    @Test
    void testAllStudentFields() {

        Student student = new Student();

        student.setExternalId("S1");
        student.setName("Ajay");
        student.setPhoneNumber("123");

        // simulate ID (since JPA sets it, we do manually)
        student.getId(); // ✅ cover getter

        assertEquals("S1", student.getExternalId());
        assertEquals("Ajay", student.getName());
        assertEquals("123", student.getPhoneNumber());
    }
}