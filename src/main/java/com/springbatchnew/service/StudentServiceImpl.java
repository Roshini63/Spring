package com.springbatchnew.service;

import com.springbatchnew.dto.StudentDto;
import com.springbatchnew.entity.Student;
import com.springbatchnew.exception.ResourceNotFoundException;
import com.springbatchnew.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo) {
        this.repo = repo;
    }

    @Override
    public StudentDto create(StudentDto dto) {

        Student student = new Student();
        student.setExternalId(dto.externalId());
        student.setName(dto.name());
        student.setPhoneNumber(dto.phoneNumber());

        Student saved = repo.save(student);

        // ✅ Return DTO (NO id exposure)
        return new StudentDto(
                saved.getExternalId(),
                saved.getName(),
                saved.getPhoneNumber()
        );
    }

    @Override
    public StudentDto getById(Long id) {

        Student student = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id)
                );

        return new StudentDto(
                student.getExternalId(),
                student.getName(),
                student.getPhoneNumber()
        );
    }

    @Override
    public StudentDto update(Long id, StudentDto dto) {

        Student student = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id)
                );

        student.setName(dto.name());
        student.setPhoneNumber(dto.phoneNumber());

        Student updated = repo.save(student);

        return new StudentDto(
                updated.getExternalId(),
                updated.getName(),
                updated.getPhoneNumber()
        );
    }

    @Override
    public void delete(Long id) {

        Student student = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id)
                );

        repo.delete(student);
    }
}