package org.varun.attendanceattenservice.Service;

import org.varun.attendanceattenservice.Dtos.StudentRegistrationReqDto;
import org.varun.attendanceattenservice.Models.Student;

import java.util.List;

public interface StudentService {

    String registerStudent(StudentRegistrationReqDto request);

    String deleteStudent(Long studentId);

    List<Student> getAbsentStudentsToday();

    List<Student> getAllStudents();
}
