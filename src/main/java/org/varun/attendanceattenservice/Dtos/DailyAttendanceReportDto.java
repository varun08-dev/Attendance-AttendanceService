package org.varun.attendanceattenservice.Dtos;


import lombok.*;

import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DailyAttendanceReportDto {

    private long totalPresent;

    private long lateCount;

    private long recognizedStudents;

    private List<Long> studentIds;
}
