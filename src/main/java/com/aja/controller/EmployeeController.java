package com.aja.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aja.entity.Employee;
import com.aja.service.impl.EmployeeServiceImpl;

@RequestMapping("/employees")
@RestController
public class EmployeeController {
	
	
	private EmployeeServiceImpl serviceImpl;

	
	public EmployeeController(EmployeeServiceImpl serviceImpl) {
		super();
		this.serviceImpl = serviceImpl;
	}


	@PostMapping("/create")
	public Employee saveEmployee(@RequestBody    Employee employee)
	{
		return serviceImpl.createEmployee(employee);
		
	}
	
//	@PostMapping("/create")
//	public String saveEmployee(@RequestBody    Employee employee)
//	{
//		Employee e=serviceImpl.createEmployee(employee);
//		if(e!=null)
//		{
//			return "Employee Record inserted Successfully";
//		}
//		else
//		{
//			return "Employee Record  not inserted Successfully";
//		}
//		
//		
//	}
	
	
	@GetMapping("/fetch")
	public List<Employee> fetchAllEmployees()
	{
		return serviceImpl.fetchAllEmployees();
		
	}
	
	@GetMapping("/fetch/{eid}")
	public Employee fetchById(@PathVariable Long eid)
	{
	    return serviceImpl.fetchById(eid);
	}
	
	@DeleteMapping("/{eid}")
	public void deleteEmployee(@PathVariable   Long eid)
	{
		serviceImpl.softDelete(eid);
	}

}
