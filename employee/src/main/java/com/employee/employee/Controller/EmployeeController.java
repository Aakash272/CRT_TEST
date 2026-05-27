package com.employee.employee.Controller;

import com.employee.employee.entity.EmployeeEntity;
import com.employee.employee.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    // Add employee
    @PostMapping
    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity emp){
        return employeeService.save(emp);
    }

    @GetMapping("/{id}")
    public EmployeeEntity getEmployee(@PathVariable Long id){
        return employeeService.getById(id);
    }

    @GetMapping
    public List<EmployeeEntity> getAll(){
        return employeeService.getAll();
    }
}