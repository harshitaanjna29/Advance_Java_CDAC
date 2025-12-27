package com.example.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;

@RestController
public class StudentController {

	@Autowired
	private StudentRepository repo;
	
	@PostMapping("/add")
	public Student addStudent(@RequestBody Student student) {
		return repo.save(student);
	}
}
