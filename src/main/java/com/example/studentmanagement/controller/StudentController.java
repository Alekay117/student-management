package com.example.studentmanagement.controller;

import com.example.studentmanagement.dto.*;
import com.example.studentmanagement.projection.StudentView;
import com.example.studentmanagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @PostMapping
    public ResponseEntity<ApiResponse<StudentDto>> create(@Validated @RequestBody StudentDto dto) {
        return new ResponseEntity<>(
                ApiResponse.of(service.createStudent(dto), HttpStatus.CREATED, "Created"),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentDto>>> list() {
        return ResponseEntity.ok(ApiResponse.of(service.getAllStudents(), HttpStatus.OK, "OK"));
    }

    @GetMapping("/views")
    public ResponseEntity<ApiResponse<List<StudentView>>> views() {
        return ResponseEntity.ok(ApiResponse.of(service.getAllStudentViews(), HttpStatus.OK, "OK"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.of(null, HttpStatus.OK, "Deleted"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentDto>> update(@PathVariable Long id, @RequestBody StudentDto dto) {
        return ResponseEntity.ok(ApiResponse.of(service.updateStudent(id, dto), HttpStatus.OK, "Updated"));
    }
}
