package com.payship.payShipService.Controller;

import com.payship.payShipService.Service.PayslipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payslip")
@CrossOrigin(origins = "*")
public class PayslipController {

    @Autowired
    private PayslipService service;

    @GetMapping("/{employeeId}")
    public double getSalary(@PathVariable Long employeeId) {
        return service.calculateSalary(employeeId);
    }
}