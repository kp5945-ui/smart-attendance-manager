package com.kushal.smartattendancemanager.repository;

import com.kushal.smartattendancemanager.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findBySubjectSubjectId(Long subjectId);
}