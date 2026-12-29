package com.example.FilterDemo.service;

import com.example.FilterDemo.dto.StudentDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    public void createStudent(StudentDto studentDto){
        System.out.println("Student create successfully");
        System.out.println(studentDto.getName());
        System.out.println(studentDto.getEmail());
    }
}
