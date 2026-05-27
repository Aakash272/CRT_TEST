package com.Attendace.Attandance.Service;



import com.Attendace.Attandance.entity.AttandanceEntity;
import com.Attendace.Attandance.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository repository;

    public AttandanceEntity saveAttendance(
            AttandanceEntity attendance) {

        return repository.save(attendance);
    }

    public AttandanceEntity getAttendanceByEmployeeId(
            Long employeeId) {

        return repository.findByEmployeeId(employeeId);
    }
}