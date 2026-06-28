package com.kushal.smartattendancemanager.service;

import com.kushal.smartattendancemanager.entity.Subject;
import com.kushal.smartattendancemanager.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    public Subject saveSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    public List<Subject> getSubjectsByUserId(Long userId) {
        return subjectRepository.findByUserUserId(userId);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }
}
