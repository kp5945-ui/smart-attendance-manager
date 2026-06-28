package com.kushal.smartattendancemanager.controller;

import com.kushal.smartattendancemanager.entity.Subject;
import com.kushal.smartattendancemanager.service.SubjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @PostMapping
    public Subject createSubject(@RequestBody Subject subject) {
        return subjectService.saveSubject(subject);
    }

    @GetMapping
    public List<Subject> getAllSubjects() {
        return subjectService.getAllSubjects();
    }

    @GetMapping("/user/{userId}")
    public List<Subject> getSubjectsByUserId(@PathVariable Long userId) {
        return subjectService.getSubjectsByUserId(userId);
    }
}
