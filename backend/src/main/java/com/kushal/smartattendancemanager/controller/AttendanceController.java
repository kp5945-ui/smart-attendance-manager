package com.kushal.smartattendancemanager.controller;

import com.kushal.smartattendancemanager.entity.Attendance;
import com.kushal.smartattendancemanager.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    public Attendance createAttendance(@RequestBody Attendance attendance) {
        return attendanceService.saveAttendance(attendance);
    }

    @GetMapping
    public List<Attendance> getAllAttendance() {
        return attendanceService.getAllAttendance();
    }

    @GetMapping("/percentage/{subjectId}")
public double getAttendancePercentage(
        @PathVariable Long subjectId) {

    return attendanceService.calculateAttendancePercentage(subjectId);
}
}
