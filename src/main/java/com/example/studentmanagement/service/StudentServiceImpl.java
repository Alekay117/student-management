package com.example.studentmanagement.service;
import com.example.studentmanagement.dto.StudentDto;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.mapper.StudentMapper;
import com.example.studentmanagement.projection.StudentView;
import com.example.studentmanagement.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private final StudentMapper mapper;

    @Override
    public StudentDto createStudent(StudentDto dto) {
        repository.findByEmail(dto.getEmail()).ifPresent(s -> {
            throw new IllegalArgumentException("Email already exists");
        });

        Student saved = repository.save(mapper.toEntity(dto));
        return mapper.toDto(saved);
    }

    @Override
    public List<StudentDto> getAllStudents() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public void deleteStudent(Long id) {
        Student existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        repository.delete(existing);
    }

    @Override
    public StudentDto updateStudent(Long id, StudentDto dto) {
        Student existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        mapper.updateEntityFromDto(dto, existing);
        return mapper.toDto(repository.save(existing));
    }

    @Override
    public List<StudentView> getAllStudentViews() {
        return repository.findAllBy();
    }
}
