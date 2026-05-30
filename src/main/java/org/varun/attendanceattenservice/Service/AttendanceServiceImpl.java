package org.varun.attendanceattenservice.Service;

import lombok.*;
import org.springframework.stereotype.Service;
import org.varun.attendanceattenservice.Dtos.AttendancePercentageResponseDto;
import org.varun.attendanceattenservice.Dtos.AttendanceResponseDto;
import org.varun.attendanceattenservice.Dtos.DailyAttendanceReportDto;
import org.varun.attendanceattenservice.Dtos.MarkAttendanceRequestDto;
import org.varun.attendanceattenservice.Models.Attendance;
import org.varun.attendanceattenservice.Models.RecognitionLog;
import org.varun.attendanceattenservice.Repositories.AttendanceRepository;
import org.varun.attendanceattenservice.Repositories.RecognitionRepository;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
@Getter
@Setter
@Builder
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private  final RecognitionRepository recognitionRepository;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository, RecognitionRepository recognitionRepository) {
        this.attendanceRepository = attendanceRepository;
        this.recognitionRepository = recognitionRepository;
    }

    @Override
    public AttendanceResponseDto markAttendance(MarkAttendanceRequestDto request) {

        if(request.getConfidence() < 70) {

            RecognitionLog log = RecognitionLog.builder()
                    .studentId(request.getStudentId())
                    .confidence(request.getConfidence())
                    .deviceId(request.getDeviceId())
                    .livenessPassed(request.getLivenessPassed())
                    .timestamp(LocalDateTime.now())
                    .recognitionStatus("Low Confidance")
                    .build();

            recognitionRepository.save(log);

            return AttendanceResponseDto.builder()
                    .success(false)
                    .message("Low confidence face match")
                    .timestamp(LocalDateTime.now())
                    .build();
        }

        if(!request.getLivenessPassed()) {

            RecognitionLog log = RecognitionLog.builder()
                    .studentId(request.getStudentId())
                    .confidence(request.getConfidence())
                    .deviceId(request.getDeviceId())
                    .livenessPassed(request.getLivenessPassed())
                    .timestamp(LocalDateTime.now())
                    .recognitionStatus("Liveness detection failed")
                    .build();

            recognitionRepository.save(log);

            return  AttendanceResponseDto.builder()
                    .success(false)
                    .message("Liveness detection failed")
                    .timestamp(LocalDateTime.now())
                    .build();
        }

        LocalTime now = LocalTime.now();
        String status;
        if (now.isAfter(LocalTime.of(9,15))){
            status = "LATE";
        }else {
            status ="PRESENT";
        }
        Attendance attendance = Attendance.builder()
                .studentId(request.getStudentId())
                .confidence(request.getConfidence())
                .livenessPassed(request.getLivenessPassed())
                .markedAt(LocalDateTime.now())
                .status(status)
                .deviceId(request.getDeviceId())
                .build();

        Optional<Attendance> latestAttendance= attendanceRepository.findTopByStudentIdOrderByMarkedAtDesc(request.getStudentId());

        if (latestAttendance.isPresent()){
            Duration duration= Duration.between(latestAttendance.get().getMarkedAt(), LocalDateTime.now());

            if (duration.toMinutes()<5){
                return AttendanceResponseDto.builder()
                        .success(false)
                        .message("Attendance already marked recently")
                        .timestamp(LocalDateTime.now())
                        .build();
            }
        }
        attendanceRepository.save(attendance);

        RecognitionLog log = RecognitionLog.builder()
                .studentId(request.getStudentId())
                .confidence(request.getConfidence())
                .deviceId(request.getDeviceId())
                .livenessPassed(request.getLivenessPassed())
                .timestamp(LocalDateTime.now())
                .recognitionStatus("Success")
                .build();

        recognitionRepository.save(log);

        return AttendanceResponseDto.builder()
                .success(true)
                .message("Attendance marked successfully")
                .timestamp(LocalDateTime.now())
                .build();
    }


    @Override
    public List<Attendance> getStudentAttendance(Long studentId) {
        return attendanceRepository.findAttendanceByStudentId(studentId);
    }

    @Override
    public AttendancePercentageResponseDto getStudentPercentage(Long StudentId) {
        List<Attendance> attendance= attendanceRepository.findAttendanceByStudentId(StudentId);
         long total = (long) attendance.size();

         long present = attendance.stream()
                 .filter(a->
                         a.getStatus().equals("PRESENT"))
                 .count();

         double percentage = ((double) present/total)*100;

         return new AttendancePercentageResponseDto(StudentId,percentage);


    }

    ///generate report daily
    @Override
    public DailyAttendanceReportDto getDailyReport() {

        LocalDateTime start = LocalDateTime.now().toLocalDate().atStartOfDay();
        LocalDateTime end = LocalDateTime.now().toLocalDate().atTime(23,59,59);
        List<Attendance> attendances = attendanceRepository.findAttendanceByMarkedAtIsBetween(start,end);

        long totalPresent = attendances.size();

        long late = attendances.stream().filter(a->
                a.getStatus().equals("LATE"))
                .count();

        List<Long> studentIDs= attendances.stream().map(attendance -> attendance.getStudentId()).distinct().toList();

        return new  DailyAttendanceReportDto(totalPresent,late,studentIDs.size(),studentIDs);
    }


    ///generate report between given date
    @Override
    public DailyAttendanceReportDto getReportBetween(LocalDate startDate, LocalDate endDate) {
        LocalDateTime start = startDate.atStartOfDay();
        LocalDateTime end = endDate.atTime(23,59,59);

        List<Attendance> attendances = attendanceRepository.findAttendanceByMarkedAtIsBetween(start,end);

        long totalPresent = attendances.size();
        long late = attendances.stream().filter(attendance -> attendance.getStatus().equals("LATE")).count();

        List<Long> studentIds= attendances.stream().map(
                attendance -> attendance.getStudentId()
        ).distinct().toList();


        return new DailyAttendanceReportDto(totalPresent,late,studentIds.size(),studentIds);
    }

    @Override
    public List<Attendance> getTodayAttendance() {
       LocalDate today = LocalDate.now();
       LocalDateTime start = today.atStartOfDay();

       LocalDateTime end = today.atTime(23,59,59);
       List<Attendance> attendances = attendanceRepository.findAttendanceByMarkedAtIsBetween(start,end);
       return attendances;
    }
}
