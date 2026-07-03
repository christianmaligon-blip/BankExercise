package com.spring.spring_rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.spring_rest.dto.StudentDto;
import com.spring.spring_rest.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins="*")
public class StudentRestController {
  
  private StudentService studentService;
  
  public StudentRestController(StudentService studentService) {
    this.studentService = studentService;
  }
  
  //add students REST API
  @PostMapping
  public ResponseEntity<StudentDto> createStudents(@Valid @RequestBody StudentDto theStudentDto) {
    StudentDto saved = studentService.createStudent(theStudentDto);
    
    return new ResponseEntity<>(saved, HttpStatus.CREATED);
  }
  
  @GetMapping("{id}")
  public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
    StudentDto studentDto = studentService.getStudentById(id);
    return ResponseEntity.ok(studentDto);
  }
  
  @GetMapping
  public ResponseEntity<List<StudentDto>> getAllStudents() {
    List<StudentDto> students = studentService.getAllStudents();
    
    return ResponseEntity.ok(students);
  }
  
  @PutMapping("{id}")
  public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,
                                      @Valid @RequestBody StudentDto theStudentDto) throws Exception {
    StudentDto studentDto = studentService.updateStudent(id, theStudentDto);
    
    //throws exception if email is blank or null
    if(theStudentDto.getEmail() == null || theStudentDto.getEmail().isEmpty()) {
      throw new Exception("Values can not be null or empty");
    }
    
    return ResponseEntity.ok(studentDto);
  }
  
  @PatchMapping("{id}")
  public ResponseEntity<StudentDto> patchStudent(@PathVariable Long id,
                                      @Valid @RequestBody StudentDto theStudentDto) throws Exception {
    StudentDto studentDto = studentService.patchStudent(id, theStudentDto);
    
    
    //only applicable if body has email to be updated
    if(theStudentDto.getFirstName() == null || theStudentDto.getLastName() == null) {  
    //throws exception if email is blank or null
      if(theStudentDto.getEmail() == null || theStudentDto.getEmail().isEmpty()) {
        throw new Exception("Values can not be null or empty");
      }
    }
    
    return ResponseEntity.ok(studentDto);
  }
  
  @DeleteMapping("{id}")
  public ResponseEntity<String> deleteStudentById(@PathVariable Long id) {
    studentService.deleteStudentById(id);
    
    return ResponseEntity.ok("Student with id number " + id + " successfully deleted");
  }
}
