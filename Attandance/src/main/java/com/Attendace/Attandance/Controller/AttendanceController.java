package com.Attendace.Attandance.Controller;

import com.Attendace.Attandance.entity.AttandanceEntity;
import com.Attendace.Attandance.repository.AttendanceRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {

    @Autowired
    private AttendanceRepository repository;

    @PostMapping
    public AttandanceEntity saveAttendance(
            @RequestBody AttandanceEntity attendance) {

        return repository.save(attendance);
    }

    @GetMapping("/{employeeId}")
    public AttandanceEntity getAttendance(
            @PathVariable Long employeeId) {

        return repository.findByEmployeeId(employeeId);
    }
}