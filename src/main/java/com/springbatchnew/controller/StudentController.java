package com.springbatchnew.controller;

import com.springbatchnew.dto.StudentDto;
import com.springbatchnew.service.StudentService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    public  StudentController(StudentService service){

        this.service=service;
    }

    //Create student
    @PostMapping
    public StudentDto create(@RequestBody StudentDto dto){
        return service.create(dto);

    }
    //Get Student by ID
    @GetMapping("/{id}")
    public StudentDto getById(@PathVariable Long id){

        return service.getById(id);
    }
    // Update the details of the student with id
    @PutMapping("/{id}")
    public StudentDto update(@PathVariable Long id, @RequestBody StudentDto dto){

        return service.update(id,dto);
    }
    //Delete by id
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id ){
        service.delete(id);
        return "Student deleted.";
    }


}

