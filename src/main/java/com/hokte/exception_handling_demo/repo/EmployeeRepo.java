package com.hokte.exception_handling_demo.repo;

import com.hokte.exception_handling_demo.models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
    public Optional<Employee> findByName(String name);
}
