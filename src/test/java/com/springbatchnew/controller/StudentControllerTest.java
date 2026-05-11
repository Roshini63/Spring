package com.springbatchnew.controller;

import com.springbatchnew.dto.StudentDto;
import com.springbatchnew.service.StudentService;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentControllerTest {

    // ✅ Create a fake service manually (NO MOCKITO)
    class FakeStudentService implements StudentService {

        @Override
        public StudentDto create(StudentDto dto) {
            return dto;
        }

        @Override
        public StudentDto getById(Long id) {
            return new StudentDto("S1", "TestUser", "9999999999");
        }

        @Override
        public StudentDto update(Long id, StudentDto dto) {
            return dto;
        }

        @Override
        public void delete(Long id) {
            // do nothing
        }
    }

    private final StudentService fakeService = new FakeStudentService();
    private final StudentController controller = new StudentController(fakeService);

    // ✅ 1. CREATE
    @Test
    void testCreate() {
        StudentDto input = new StudentDto("S1", "Ajay", "9876543210");

        StudentDto result = controller.create(input);

        assertNotNull(result);
        assertEquals("Ajay", result.name());
    }

    // ✅ 2. GET
    @Test
    void testGetById() {

        StudentDto result = controller.getById(1L);

        assertNotNull(result);
        assertEquals("TestUser", result.name());
    }

    // ✅ 3. UPDATE
    @Test
    void testUpdate() {

        StudentDto input = new StudentDto("S2", "Meena", "123");

        StudentDto result = controller.update(1L, input);

        assertEquals("Meena", result.name());
    }

    // ✅ 4. DELETE
    @Test
    void testDelete() {

        String result = controller.delete(1L);

        assertEquals("Student deleted.", result);
    }
}