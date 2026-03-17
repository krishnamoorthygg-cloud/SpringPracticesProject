package com.example.practicesproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.practicesproject.model.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Integer> {
 
}
