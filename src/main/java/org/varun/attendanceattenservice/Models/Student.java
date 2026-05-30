package org.varun.attendanceattenservice.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    private Long id;

    private String name;

    private String email;

    private String className;

    private String department;

    private String datasetPath;
}