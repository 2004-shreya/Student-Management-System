package com.cwm.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cwm.studentmanagement.model.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
}