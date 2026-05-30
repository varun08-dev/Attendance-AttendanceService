package org.varun.attendanceattenservice.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.varun.attendanceattenservice.Models.Attendance;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance,Long>{

    Optional<Attendance> findTopByStudentIdOrderByMarkedAtDesc(Long studentId);

    List<Attendance> findAttendanceByStudentId(Long studentId);

    List<Attendance> findAttendanceByMarkedAtIsBetween(LocalDateTime start, LocalDateTime end);



}
