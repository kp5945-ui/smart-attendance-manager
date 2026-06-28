package com.kushal.smartattendancemanager.repository;

import com.kushal.smartattendancemanager.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {

    List<Subject> findByUserUserId(Long userId);

}