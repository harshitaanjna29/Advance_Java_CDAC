package com.example.studentweb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.studentweb.model.Student;
import com.example.studentweb.model.User;
import com.example.studentweb.repository.StudentRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class AppController {
	
	@Autowired
	private StudentRepository repo;
	
	private boolean loggedIn = false;
	
	@GetMapping("/")
	public String openLoginPage() {
		return "login";
	}
	
	@PostMapping("/login")
	public String login(User user, HttpSession session) {
		if("admin".equals(user.getUsername()) && "admin123".equals(user.getPassword())) {
			
			session.setAttribute("user", user.getUsername());
			return "redirect:/addStudent";
		}
		
		return "login";
	}
	
	@GetMapping("/addStudent")
	public String openAddStudentPage(HttpSession session) {
		if(session.getAttribute("user")==null) {
			return "redirect:/";
		}
		return "addStudent";
	}
	
	@PostMapping("/saveStudent")
	public String saveStudent(Student student,HttpSession session) {
		if(session.getAttribute("user")==null) {
			return "redirect:/";
		}
		repo.save(student);
		return "redirect:/viewStudent";
	}
	@GetMapping("/viewStudent")
	public String viewStudent(Model model, HttpSession session) {

	    if (session.getAttribute("user") == null) {
	        return "redirect:/";
	    }

	    List<Student> student = repo.findAll();
	    model.addAttribute("student", student);

	    return "viewStudent";   // HTML file name
	}

	@GetMapping("/deleteStudent")
	public String deleteStudent(@RequestParam int id, HttpSession session) {

	    if (session.getAttribute("user") == null) {
	        return "redirect:/";
	    }

	    repo.deleteById(id);
	    return "redirect:/viewStudent"; 
	}
	
	@GetMapping("/editStudent")
	public String editStudent(@RequestParam int id, Model model, HttpSession session) {
		if(session.getAttribute("user")==null) {
			return "redirect:/";
		}
		Student student = repo.findById(id).get();
		model.addAttribute("student",student);
		
		return "editStudent";
	}
	
	@PostMapping("/updateStudent")
	public String updateStudent(Student student, HttpSession session) {
		if(session.getAttribute("user")==null) {
			return "redirect:/";
		}
			repo.save(student);
			return "redirect:/viewStudent";
	}

	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "login";
	}
	
	
}
