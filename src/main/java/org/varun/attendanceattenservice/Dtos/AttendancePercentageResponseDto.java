package org.varun.attendanceattenservice.Dtos;

import lombok.*;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttendancePercentageResponseDto {

    private Long studentId;

    private double percentage;
}
