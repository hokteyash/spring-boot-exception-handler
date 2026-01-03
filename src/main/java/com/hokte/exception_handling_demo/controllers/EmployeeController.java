package com.hokte.exception_handling_demo.controllers;

import com.hokte.exception_handling_demo.dto.EmpUpdateDto;
import com.hokte.exception_handling_demo.dto.ErrorResponse;
import com.hokte.exception_handling_demo.exceptions.EmpAlreadyExistException;
import com.hokte.exception_handling_demo.exceptions.NoSuchEmpExistException;
import com.hokte.exception_handling_demo.models.Employee;
import com.hokte.exception_handling_demo.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("getAllEmployee")
    public List<Employee> findAll() {
        return employeeService.findAll();
    }

    @GetMapping("getEmployee/{id}")
    public Employee findById(@PathVariable int id) {
        return employeeService.finById(id);
    }

    @PostMapping("addEmployee")
    public Employee addEmployee(@Valid @RequestBody Employee employee) {
        return employeeService.add(employee);
    }

    @PutMapping("updateEmployee/{id}")
    public Employee updateEmployee(@Valid @RequestBody EmpUpdateDto employee, @PathVariable int id) {
        return employeeService.update(employee,id);
    }

}
