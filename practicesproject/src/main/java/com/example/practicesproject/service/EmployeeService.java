package com.example.practicesproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.practicesproject.model.Employee;
import com.example.practicesproject.repository.EmployeeRepo;

@Service
public class EmployeeService implements EmployeeServiceInterface {
	
	@Autowired
	private EmployeeRepo repo;

	public List<Employee> getValue() {
		
		return repo.findAll() ;
	}

	@Override
	public void addValue(int id,String name,String loc) {
		Employee emp=new Employee(id,name,loc);
		repo.save(emp);
		
	}

	@Override
	public void update(int roll, Employee e) {
		Employee oldEmp=repo.findById(roll).orElseThrow(()->new RuntimeException("No record found"));
		oldEmp.setName(e.getName());
		oldEmp.setLoc(e.getLoc());
		repo.save(oldEmp);
		}

	@Override
	public void deleteData(int roll) {
		Employee e=repo.findById(roll).orElseThrow(()->new RuntimeException("No record found"));
		repo.delete(e);
		
	}
	

}
