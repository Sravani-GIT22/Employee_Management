package com.aja.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.aja.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
	
	Optional<Employee>findByEmail(String email);
	
	//Optional<Employee>findByIdAndIsDeletedFalse(long eId);
	
	
	@Query("from Employee where isDeleted=false And eId=:id")
	Optional<Employee>fetchActiveEmployeeId(@Param("id")   Long eId);
	
	
	@Query("from Employee where isDeleted=false")
	List<Employee> fetchActiveEmployees();
	

}
