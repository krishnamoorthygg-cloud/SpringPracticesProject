package com.example.practicesproject.service;

import java.util.List;

import com.example.practicesproject.model.Employee;

public interface EmployeeServiceInterface {

	public List<Employee> getValue();

	void addValue(int id, String name, String loc);

	public void update(int roll, Employee e);

	public void deleteData(int roll);
	
}
