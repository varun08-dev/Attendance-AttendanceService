package org.varun.attendanceattenservice.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.varun.attendanceattenservice.Dtos.AttendanceResponseDto;
import org.varun.attendanceattenservice.Dtos.MarkAttendanceRequestDto;
import org.varun.attendanceattenservice.Dtos.StudentRegistrationReqDto;
import org.varun.attendanceattenservice.Models.Attendance;
import org.varun.attendanceattenservice.Models.Student;
import org.varun.attendanceattenservice.Service.AttendanceService;
import org.varun.attendanceattenservice.Service.StudentService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final StudentService studentService;

    public AttendanceController(AttendanceService attendanceService, StudentService studentService) {
        this.attendanceService = attendanceService;

        this.studentService = studentService;
    }

    /** @used_by_AI_to_Mark_Attrendance_db */
    @PostMapping("/mark")
    public ResponseEntity<AttendanceResponseDto> markAttendance(@RequestBody MarkAttendanceRequestDto request) {

        return ResponseEntity.ok( attendanceService.markAttendance(request));
    }


    /** @Used to get the attendance of student @using StudentId */
    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasRole('STUDENT') or hasRole('TEACHER') or hasRole('ADMIN')")
    public ResponseEntity<List<Attendance>> getStudentAttendance(@PathVariable Long studentId){

        return ResponseEntity.ok(attendanceService.getStudentAttendance(studentId));
    }


    /** @Used to get the attendance @Percentage of student @using StudentId */
    @GetMapping("/student/{studentId}/percentage")
    @PreAuthorize("hasRole('STUDENT') or hasRole('TEACHER') or hasRole('ADMIN')")
    public ResponseEntity<?> getAttendancePercentage(@PathVariable Long studentId){
        return ResponseEntity.ok(attendanceService.getStudentPercentage(studentId));
    }


    /** @Used to get the @TODAY's attendance  */
    @GetMapping("/student/today")
    @PreAuthorize("hasRole('TEACHER') or hasRole('ADMIN')")
    public ResponseEntity<?> getTodayAttendance(){
            return ResponseEntity.ok(attendanceService.getTodayAttendance());
    }

    /** @Used to get the @TODAY's absentees  */
    @GetMapping("/absent/today")
    @PreAuthorize("hasRole('TEACHER') or hasRole('ADMIN')")
    public ResponseEntity<List<Student>> getTodayAbsentStudents() {

        return ResponseEntity.ok(studentService.getAbsentStudentsToday());
    }



    /** @Used to get @TODAY's Report  */
    @GetMapping("/report/today")
    @PreAuthorize("hasRole('TEACHER') or hasRole('ADMIN')")
    public ResponseEntity<?> getTodayReport(){
        return  ResponseEntity.ok(attendanceService.getDailyReport());
    }

    /**
     * @Used to get the report @BETWEEN  StartDate & EndDate
     * */
    /// GET /attendance/report/between?startDate=2026-05-01&endDate=2026-05-29
    @GetMapping("/report/between")
    @PreAuthorize("hasRole('TEACHER') or hasRole('ADMIN')")
    public ResponseEntity<?> getReportBetween(@RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(attendanceService.getReportBetween(startDate,endDate));
    }


}
