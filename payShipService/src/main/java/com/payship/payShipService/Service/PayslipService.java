package com.payship.payShipService.Service;

import com.payship.payShipService.Dto.AttendanceDTO;
import com.payship.payShipService.Dto.EmployeeDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PayslipService {

    @Autowired
    private RestTemplate restTemplate;

    private static final int TOTAL_DAYS = 30;

    public double calculateSalary(Long employeeId) {

        // STEP 1: CALL EMPLOYEE SERVICE
        EmployeeDTO employee = restTemplate.getForObject(
                "http://localhost:8081/employee/" + employeeId,
                EmployeeDTO.class
        );

        // STEP 2: CALL ATTENDANCE SERVICE
        AttendanceDTO attendance = restTemplate.getForObject(
                "http://localhost:8082/attendance/" + employeeId,
                AttendanceDTO.class
        );

        // STEP 3: CALCULATION
        double perDaySalary = employee.getBasicSalary() / TOTAL_DAYS;

        return perDaySalary * attendance.getDaysPresent();
    }
}