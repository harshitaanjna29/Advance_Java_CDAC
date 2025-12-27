package com.example.employeerest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeerest.model.Employee;
import com.example.employeerest.repository.EmployeeRepository;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	private EmployeeRepository repo;
	
	@GetMapping
	public List<Employee> getAllEmployees(){
		return repo.findAll();
	}
	@PostMapping
	public Employee addEmployee(@RequestBody Employee employee) {
		return repo.save(employee);
	}
	
	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable int id) {
		return repo.findById(id).orElse(null);
	}
	
	@PutMapping("/{id}")
	public Employee updateEmployee(@PathVariable int id, @RequestBody Employee updatedEmployee) {
		Employee existing = repo.findById(id).orElse(null);
		if(existing == null) {
			return null;
		}
		existing.setName(updatedEmployee.getName());
		existing.setDepartment(updatedEmployee.getDepartment());
		existing.setSalary(updatedEmployee.getSalary());
		
		return repo.save(existing);
	}
	@DeleteMapping("/{id}")
	public String deleteEmployee(@PathVariable int id) {
		if(!repo.existsById(id)) {
			return "employee not found";
		}
		repo.deleteById(id);
		return "employee deleted successfully";
	}
}
