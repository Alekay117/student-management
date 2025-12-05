package com.example.studentmanagement.mapper;

import com.example.studentmanagement.dto.StudentDto;
import com.example.studentmanagement.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentDto toDto(Student entity);

    Student toEntity(StudentDto dto);

    void updateEntityFromDto(StudentDto dto, @MappingTarget Student entity);
}
