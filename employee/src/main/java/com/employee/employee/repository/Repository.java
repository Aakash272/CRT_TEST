package com.employee.employee.repository;

import com.employee.employee.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<EmployeeEntity, Long> {
}