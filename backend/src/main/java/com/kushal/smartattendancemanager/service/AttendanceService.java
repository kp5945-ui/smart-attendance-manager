package com.kushal.smartattendancemanager.service;

import com.kushal.smartattendancemanager.entity.Attendance;
import com.kushal.smartattendancemanager.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public Attendance saveAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public double calculateAttendancePercentage(Long subjectId) {

        List<Attendance> attendanceList =
                attendanceRepository.findBySubjectSubjectId(subjectId);

        if (attendanceList.isEmpty()) {
            return 0.0;
        }

        long presentCount = attendanceList.stream()
                .filter(attendance -> attendance.getPresent())
                .count();

        return ((double) presentCount / attendanceList.size()) * 100;
    }
}
