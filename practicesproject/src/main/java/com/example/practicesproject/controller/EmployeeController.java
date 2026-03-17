package com.example.practicesproject.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.practicesproject.model.Employee;
import com.example.practicesproject.service.EmployeeServiceInterface;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;

@RestController
public class EmployeeController {
  
	@Autowired
	private EmployeeServiceInterface service;
	
	@GetMapping("/employee")
	public List<Employee> getValue()
	{
		return service.getValue();
	}
	
	@PostMapping("/employee")
	public String addValue(@RequestParam("id") int id,@RequestParam("name")String name,@RequestParam("loc")String loc)
	{
		service.addValue(id,name,loc);
		return "Successfully added...";
	}
	
	@PutMapping("/employee/{roll}")
	public String update(@PathVariable int roll,@RequestBody Employee e)
	{
		service.update(roll,e);
		return "Successfully updated...";
	}
	
	@DeleteMapping("/employee/{roll}")
	public String delete(@PathVariable int roll)
	{
		System.out.println(roll);
		service.deleteData(roll);
		return "Successfully Deleted...";
	}
	
//	@GetMapping("/csrf_token")
//	public CsrfToken getToken(HttpServletRequest request)
//	{
//		return (CsrfToken) request.getAttribute("_csrf");
//	}
	
	@GetMapping("/")
	public String getSession(HttpServletRequest request)
	{
		 
		return request.getSession().getId();
	}
}
