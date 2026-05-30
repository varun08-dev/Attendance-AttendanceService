package org.varun.attendanceattenservice.Dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RecognitionLogResponseDto {

    private Long studentId;

    private Double confidence;

    private Boolean livenessPassed;

    private String recognitionStatus;

    private LocalDateTime timestamp;

    private String deviceId;
}
