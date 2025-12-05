package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.StudentDto;
import com.example.studentmanagement.projection.StudentView;

import java.util.List;

public interface StudentService {

    StudentDto createStudent(StudentDto dto);

    List<StudentDto> getAllStudents();

    void deleteStudent(Long id);

    StudentDto updateStudent(Long id, StudentDto dto);

    List<StudentView> getAllStudentViews();
}
