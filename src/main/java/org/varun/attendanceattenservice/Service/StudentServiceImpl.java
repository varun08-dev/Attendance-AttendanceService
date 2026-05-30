package org.varun.attendanceattenservice.Service;

import org.springframework.stereotype.Service;
import org.varun.attendanceattenservice.Dtos.StudentRegistrationReqDto;
import org.varun.attendanceattenservice.Models.Attendance;
import org.varun.attendanceattenservice.Models.Student;
import org.varun.attendanceattenservice.Repositories.AttendanceRepository;
import org.varun.attendanceattenservice.Repositories.StudentRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Service
public class StudentServiceImpl implements StudentService{

    private StudentRepository studentRepository;
    private AttendanceRepository attendanceRepository;

    public StudentServiceImpl(StudentRepository studentRepository, AttendanceRepository attendanceRepository) {
        this.studentRepository = studentRepository;
        this.attendanceRepository = attendanceRepository;
    }

    @Override
    public String registerStudent(StudentRegistrationReqDto request) {

        Student student = Student.builder()
                .id(request.getId())
                .name(request.getName())
                .email(request.getEmail())
                .className(request.getClassName())
                .department(request.getDepartment())
                .datasetPath("dataset/"+request.getId()).build();

        studentRepository.save(student);

        return "Student registered Successfully";
    }

    @Override
    public String deleteStudent(Long studentId) {
       Student student= studentRepository.findStudentById(studentId);
       studentRepository.deleteStudentById(studentId);
       String statement= "Student with id : "+ student.getId() +" and Name : " + student.getName() +" deleted Successfully";
       return statement;
    }

    @Override
    public List<Student> getAbsentStudentsToday() {
        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.atTime(23,59,59);

        List<Attendance> attendances = attendanceRepository.findAttendanceByMarkedAtIsBetween(start,end);

        List<Long> PresentStudentIds = attendances.stream().map(attendance ->
                attendance.getStudentId()).distinct().toList();

        List<Student> allStudents = studentRepository.findAll();

        return allStudents.stream().filter(student -> !PresentStudentIds.contains(student.getId())).toList();
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
