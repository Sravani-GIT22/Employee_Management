package com.aja.service;

import java.util.List;

import com.aja.entity.Employee;

public interface EmployeeService {
	
	Employee createEmployee(Employee employee);
	
	List<Employee>fetchAllEmployees();
	
	Employee fetchById(Long eid);
	
	void softDelete(Long eid);
	

}
