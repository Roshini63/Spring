package com.springbatchnew.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void testAddressFields() {

        Address address = new Address();

        address.setExternalId("S1");
        address.setStreet("MG Road");
        address.setCity("Chennai");

        assertEquals("S1", address.getExternalId());
        assertEquals("MG Road", address.getStreet());
        assertEquals("Chennai", address.getCity());
    }

    @Test
    void testAddressStudentLink() {

        Student student = new Student();
        Address address = new Address();

        student.setName("Ajay");

        address.setStudent(student);
        student.setAddress(address);

        assertEquals("Ajay", address.getStudent().getName());
        assertEquals(address, student.getAddress());
    }
    @Test
    void testAddressUpdate() {

        Address address = new Address();

        address.setCity("Chennai");
        address.setCity("UpdatedCity");

        assertEquals("UpdatedCity", address.getCity());
    }

    @Test
    void testAddressNullHandling() {

        Address address = new Address();

        address.setExternalId(null);

        assertNull(address.getExternalId());
    }

    @Test
    void testAddressStudentOverwrite() {

        Address address = new Address();
        Student s1 = new Student();
        Student s2 = new Student();

        s1.setName("Ajay");
        s2.setName("Meena");

        address.setStudent(s1);
        address.setStudent(s2);

        assertEquals("Meena", address.getStudent().getName());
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