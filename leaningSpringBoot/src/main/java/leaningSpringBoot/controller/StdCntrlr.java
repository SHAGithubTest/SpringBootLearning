package leaningSpringBoot.controller;


import leaningSpringBoot.dto.AddStudentDTP;
import leaningSpringBoot.dto.StdDTO;
import leaningSpringBoot.entity.Student;
import leaningSpringBoot.repository.StudentRepository;
import leaningSpringBoot.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StdCntrlr {

    //public final StudentRepository studentRepository;

  private final StudentService studentService;

/*
    public StdCntrlr(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }*/

    @GetMapping("/students")
    public ResponseEntity<List<StdDTO>> getAllStudent(){

        return ResponseEntity.ok(studentService.getAllStudents());
        //return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());


        //return studentService.getAllStudents();
        // return new StdDTO(1L, "John Doe", "john.doe@example.com");
    }


    @GetMapping("/students/{id}")
    public ResponseEntity<StdDTO> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
        //return studentService.getStudentById(id);
    }


    @PostMapping("/students")
    public ResponseEntity<StdDTO> createStudent(@RequestBody AddStudentDTP  addStudentDTP) {

        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentDTP));

    }


    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

















}
