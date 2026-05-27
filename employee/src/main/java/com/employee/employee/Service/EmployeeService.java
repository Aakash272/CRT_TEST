package com.employee.employee.Service;

import com.employee.employee.entity.EmployeeEntity;
import com.employee.employee.repository.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private Repository repo;

    public EmployeeEntity save(EmployeeEntity emp){
        return repo.save(emp);
    }

    public EmployeeEntity getById(Long id){
        return repo.findById(id).orElse(null);
    }

    public List<EmployeeEntity> getAll(){
        return repo.findAll();
    }
}