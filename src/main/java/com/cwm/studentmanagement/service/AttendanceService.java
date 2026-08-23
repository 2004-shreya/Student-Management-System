package com.cwm.studentmanagement.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cwm.studentmanagement.model.Attendance;
import com.cwm.studentmanagement.model.Students;
import com.cwm.studentmanagement.repository.AttendanceRepository;
import com.cwm.studentmanagement.repository.StudentRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    public Attendance markAttendance(Long studentId, String status) {
        Students student = studentRepository.findById(studentId).orElseThrow();

        Attendance attendance = new Attendance();
        attendance.setDate(LocalDate.now());
        attendance.setStatus(status);
        attendance.setStudent(student);

        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }
}