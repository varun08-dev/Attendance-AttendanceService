package org.varun.attendanceattenservice.Dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MarkAttendanceRequestDto {

    private Long studentId;

    private Double confidence;

    private Boolean livenessPassed;

    private String deviceId;
}
