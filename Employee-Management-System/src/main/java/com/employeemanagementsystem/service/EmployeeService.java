package com.employeemanagementsystem.service;

import com.employeemanagementsystem.entity.Employee;
import com.employeemanagementsystem.repositories.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepo repo;

    public EmployeeService(EmployeeRepo repo){
        this.repo=repo;
    }
    public Employee save(Employee employee) {
        return repo.save(employee);
    }

    public List<Employee> findAll() {
        return repo.findAll();
    }

    public Employee findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
