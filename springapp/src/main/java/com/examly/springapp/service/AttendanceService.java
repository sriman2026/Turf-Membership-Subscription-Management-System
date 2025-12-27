package com.examly.springapp.service;

import com.examly.springapp.model.Attendance;
import java.util.List;

public interface AttendanceService {
    Attendance getAttendanceById(Long id);
    Attendance saveAttendance(Attendance attendance);
    List<Attendance> getAllAttendances();
    Attendance updateAttendance(Attendance attendance);
}