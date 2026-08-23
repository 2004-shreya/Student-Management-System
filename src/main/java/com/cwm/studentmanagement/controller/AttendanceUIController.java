package com.cwm.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cwm.studentmanagement.model.Attendance;
import com.cwm.studentmanagement.model.Students;
import com.cwm.studentmanagement.repository.StudentRepository;
import com.cwm.studentmanagement.service.AttendanceService;

@Controller
@RequestMapping("/attendance-ui")
public class AttendanceUIController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private StudentRepository studentRepository;

    // Show attendance page
    @GetMapping
    public String showAttendancePage(Model model) {
        List<Students> students = studentRepository.findAll();
        List<Attendance> attendanceList = attendanceService.getAllAttendance();

        model.addAttribute("students", students);
        model.addAttribute("attendanceList", attendanceList);

        return "attendance";
    }

    // Mark attendance
    @PostMapping("/mark")
    public String markAttendance(@RequestParam Long studentId,
                                @RequestParam String status) {

        attendanceService.markAttendance(studentId, status);
        return "redirect:/attendance-ui";
    }
}