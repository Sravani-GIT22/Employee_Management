package com.aja.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.aja.entity.Employee;
import com.aja.repo.EmployeeRepository;
import com.aja.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	private EmployeeRepository employeeRepository;  //METHODS COMING ARE SAVE/FINDALL/FINDBYID/CREATE
	

	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee createEmployee(Employee employee) {
		// TODO Auto-generated method stub
		
		Optional<Employee> byEmail = employeeRepository.findByEmail(employee.getEmail());
		if (byEmail.isPresent()) {
		    return byEmail.get();
		} else {
		    employee.setDeleted(false);
		    return employeeRepository.save(employee);
		}
		
	}

	@Override
	public List<Employee> fetchAllEmployees() {
		// TODO Auto-generated method stub
		return employeeRepository.fetchActiveEmployees();
	}

	@Override
	public Employee fetchById(Long eid) {
		// TODO Auto-generated method stub
		return employeeRepository.fetchActiveEmployeeId(eid).get();
	}

	@Override
	public void softDelete(Long eid) {
		// TODO Auto-generated method stub
		Employee employee=null;
		Optional<Employee> fetchActiveEmployeeId=employeeRepository.fetchActiveEmployeeId(eid);
		if(fetchActiveEmployeeId.isPresent())
		{
			employee=fetchActiveEmployeeId.get();
			employee.setDeleted(true);
			employeeRepository.save(employee);
			
		}
		
	}

}
