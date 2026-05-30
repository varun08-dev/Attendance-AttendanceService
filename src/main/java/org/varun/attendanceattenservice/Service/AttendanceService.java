package org.varun.attendanceattenservice.Service;

import org.varun.attendanceattenservice.Dtos.AttendancePercentageResponseDto;
import org.varun.attendanceattenservice.Dtos.AttendanceResponseDto;
import org.varun.attendanceattenservice.Dtos.DailyAttendanceReportDto;
import org.varun.attendanceattenservice.Dtos.MarkAttendanceRequestDto;
import org.varun.attendanceattenservice.Models.Attendance;
import org.varun.attendanceattenservice.Models.Student;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceService {

    AttendanceResponseDto markAttendance(
            MarkAttendanceRequestDto request
    );

    List<Attendance> getStudentAttendance(Long studentId);

    AttendancePercentageResponseDto getStudentPercentage(Long StudentId);

    DailyAttendanceReportDto getDailyReport();

    DailyAttendanceReportDto getReportBetween(LocalDate startDate, LocalDate endDate);

    List<Attendance> getTodayAttendance();


}
