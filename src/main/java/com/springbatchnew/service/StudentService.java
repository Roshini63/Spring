package com.springbatchnew.service;


import com.springbatchnew.dto.StudentDto;

public interface StudentService {

    StudentDto create(StudentDto dto);

    StudentDto getById(Long id);

    StudentDto update(Long id, StudentDto dto);

    void delete(Long id);
}
