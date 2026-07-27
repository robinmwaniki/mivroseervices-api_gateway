package com.library.studentservice.service.impl;

import com.library.studentservice.dto.StudentDto;
import com.library.studentservice.entity.Student;
import com.library.studentservice.repository.StudentRepository;
import com.library.studentservice.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public StudentDto saveStudent(StudentDto dto) {

        Student student = Student.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .build();

        return mapToDto(repository.save(student));
    }

    @Override
    public List<StudentDto> getAllStudents() {

        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return mapToDto(student);
    }

    @Override
    public StudentDto updateStudent(Long id, StudentDto dto) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());

        return mapToDto(repository.save(student));
    }

    @Override
    public void deleteStudent(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        repository.delete(student);
    }

    private StudentDto mapToDto(Student student) {

        return StudentDto.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                .build();
    }
}