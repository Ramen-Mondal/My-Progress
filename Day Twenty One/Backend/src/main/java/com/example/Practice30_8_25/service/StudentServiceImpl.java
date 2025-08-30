package com.example.Practice30_8_25.service;

import com.example.Practice30_8_25.dto.AddStudentDto;
import com.example.Practice30_8_25.entity.Student;
import com.example.Practice30_8_25.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class StudentServiceImpl implements StudentService{

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public void addNewStudent(AddStudentDto addStudentDto) {
        Student student = modelMapper.map(addStudentDto,Student.class);
        studentRepository.save(student);
    }
}
