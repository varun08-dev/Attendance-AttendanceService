package org.varun.attendanceattenservice.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.varun.attendanceattenservice.Dtos.StudentRegistrationReqDto;
import org.varun.attendanceattenservice.Models.Student;
import org.varun.attendanceattenservice.Service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /** @Used used by ADMIN to register new Student*/
    @PostMapping("/register")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> registerStudent(@RequestBody StudentRegistrationReqDto request){
        return ResponseEntity.ok(studentService.registerStudent(request));
    }

    /** @Used used by ADMIN to delete existing Student*/
    @DeleteMapping("/delete/{studentId}")
    @PreAuthorize("hasRole('ADMIN')")
    public  ResponseEntity<?> deleteStudent(@PathVariable Long studentId){
        return ResponseEntity.ok(studentService.deleteStudent(studentId));
    }

    /** @Used used by ADMIN to get all Student*/
    @GetMapping
    public ResponseEntity<List<Student>> getStudents(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }
}
