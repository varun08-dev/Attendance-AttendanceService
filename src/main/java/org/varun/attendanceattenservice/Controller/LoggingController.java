package org.varun.attendanceattenservice.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.varun.attendanceattenservice.Dtos.RecognitionLogRequestDto;
import org.varun.attendanceattenservice.Models.RecognitionLog;
import org.varun.attendanceattenservice.Repositories.RecognitionRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/recognition")
public class LoggingController {

    private final RecognitionRepository recognitionRepository;

    public LoggingController(RecognitionRepository recognitionRepository) {
        this.recognitionRepository = recognitionRepository;
    }

    /** @Used by Ai to log unknown Recognition*/
    @PostMapping("/log")
    public ResponseEntity<?> logRecognition(@RequestBody RecognitionLogRequestDto logRequestDto){
        RecognitionLog log = RecognitionLog.builder()
                .studentId(logRequestDto.getStudentId())
                .recognitionStatus(logRequestDto.getRecognitionStatus())
                .confidence(logRequestDto.getConfidence())
                .timestamp(LocalDateTime.now())
                .livenessPassed(logRequestDto.getLivenessPassed())
                .deviceId(logRequestDto.getDeviceId())
                .build();
        recognitionRepository.save(log);
        return ResponseEntity.ok().build();
    }


    /** @Used by ADMIN to get the unknown recognition on DAte*/
    /// GET  /recognition/log/unknown?date=2026-05-01
    @GetMapping("/log/unknown")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getUnknowLogs(@RequestParam LocalDate date){
        LocalDate today = date;
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.atTime(23,59,59);
        List<RecognitionLog> recognitionLogs = recognitionRepository.findRecognitionLogsByTimestampBetween(start,end);
        return ResponseEntity.ok(recognitionLogs);
    }
}
