package org.varun.attendanceattenservice.Dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentRegistrationReqDto {

    private Long id;

    private String name;

    private String email;

    private String className;

    private String department;
}
