package com.Attendace.Attandance.repository;

import com.Attendace.Attandance.entity.AttandanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<AttandanceEntity, Long> {


    AttandanceEntity findByEmployeeId(Long employeeId);
}