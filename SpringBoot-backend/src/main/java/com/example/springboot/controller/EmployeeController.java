package com.example.springboot.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot.exceptions.ResourceNotFoundException;
import com.example.springboot.model.Employee;
import com.example.springboot.repository.EmployeeRepository;

import jakarta.websocket.server.PathParam;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/v1/")
public class EmployeeController {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	//get All employees
	@GetMapping("/employees")
	public List<Employee> getAllEmployees(){
		return  employeeRepository.findAll();
	}

	
	//create Employee rest API
	@PostMapping("/add-employee")
	public Employee createEmployee(@RequestBody Employee employee) {
		System.out.println(employee);
		return employeeRepository.save(employee);
	}
	
	
	//GET emplployee by ID.
	@GetMapping("/employee/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
		 Employee employee = employeeRepository.findById(id)
		 .orElseThrow(()-> new ResourceNotFoundException("Employee not exist with ID :"+id));
		 return new ResponseEntity<Employee>(employee, HttpStatus.OK);
	}
	
	
	//UPDATE employee REST API.
	@PutMapping("/employee/{id}")
	public ResponseEntity<Employee> updateEmployee(
			@PathVariable Long id,
			@RequestBody Employee employeeRequest){
		
		 Employee  employee = employeeRepository.findById(id)
				 .orElseThrow(()-> new ResourceNotFoundException("Employee not exist with ID :"+id));
		 
		  employee.setFirstName(employeeRequest.getFirstName());
		  employee.setLastName(employeeRequest.getLastName());
		  employee.setEmailId(employeeRequest.getEmailId());
		 
		  Employee updatedEmployee = employeeRepository.save(employee);
		return new ResponseEntity<Employee>(updatedEmployee, HttpStatus.OK);
	}
	
	//DELETE employee REST API
	 @DeleteMapping("/employee/{id}")
	public ResponseEntity<Map<String, Boolean>> deleteEmployeeById(@PathVariable Long id){
		 Employee employee = employeeRepository.findById(id)
		 .orElseThrow(()-> new ResourceNotFoundException("Employee not exist with ID :"+id));
		 
		 employeeRepository.delete(employee);
		 Map<String, Boolean> response= new HashMap<String, Boolean>();
		 response.put("DELETE",Boolean.TRUE);
   return new ResponseEntity<Map<String,Boolean>>(response,HttpStatus.OK);
	}
	
	
	

}
