package com.example.Practice30_8_25.controller;


import com.example.Practice30_8_25.dto.AddStudentDto;
import com.example.Practice30_8_25.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<Void> getAllStudent(@RequestBody AddStudentDto addStudentDto){
        studentService.addNewStudent(addStudentDto);
        return ResponseEntity.noContent().build();
    }

}
