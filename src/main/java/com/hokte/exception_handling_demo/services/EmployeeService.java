package com.hokte.exception_handling_demo.services;

import com.hokte.exception_handling_demo.exceptions.EmpAlreadyExistException;
import com.hokte.exception_handling_demo.exceptions.NoSuchEmpExistException;
import com.hokte.exception_handling_demo.models.Employee;
import com.hokte.exception_handling_demo.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    public List<Employee> findAll() {
        return employeeRepo.findAll();
    }

    // have to start from here -> searching employee via id
    public Employee finById(int id) {
        Employee emp = employeeRepo.findById(id).orElse(null);
        if(emp==null)
            throw new NoSuchEmpExistException("Employee with id " + id + " not found");
        return emp;
    }

    public Employee add(Employee employee) {
        Employee emp = employeeRepo.findByName(employee.getName()).orElse(null);
        if(emp!=null)
            throw new EmpAlreadyExistException("Employee with name " + employee.getName() + " already exists");
        return employeeRepo.save(employee);
    }

    public Employee update(Employee employee, int id) {
        Employee emp = employeeRepo.findById(id).orElse(null);
        if(emp==null)
            throw new NoSuchEmpExistException("Employee with id " + id + " not found");
        Employee duplicateName = employeeRepo.findByName(employee.getName()).orElse(null);
        if(duplicateName!=null)
            throw new EmpAlreadyExistException("Employee with name " + employee.getName() + " already exists");
        emp.setName(employee.getName());
        emp.setAge(employee.getAge());
        return employeeRepo.save(emp);
    }
}
