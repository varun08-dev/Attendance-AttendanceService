package org.varun.attendanceattenservice.Dtos;

import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceResponseDto {

    private boolean success;

    private String message;

    private LocalDateTime timestamp;
}
