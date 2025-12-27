package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.model.Library;
import com.example.repository.LibraryRepository;

@Controller
public class LibraryController {

	@Autowired
	private LibraryRepository repo;
	
	@GetMapping("/addbook")
	public String openAddbookPage() {
		return "addbook";
	}
	
	@PostMapping("/saveBook")
	public String saveBook(Library library) {
		repo.save(library);
		return "redirect:/viewBook";
	}
	
	@GetMapping("/viewBook")
	public String viewBook(Model model) {
		List<Library> library =repo.findAll();
		model.addAttribute("library",library);
		return "viewBook";
		
	}
	
	@GetMapping("/deleteBook")
	public String deleteBook(@RequestParam int id) {
		repo.deleteById(id);
		return "redirect:/viewBook";
	}
	
	@GetMapping("/editBook")
	public String editBook(@RequestParam int id, Model model) {
		Library library = repo.findById(id).get();
		
		model.addAttribute("library",library);
		return "editBook";
	}
	
	@PostMapping("/updateBook")
	public String updateBook(Library library) {
		repo.save(library);
		return "redirect:/viewBook";
	}
	
	 
	@GetMapping("/searchById")
	public String searchById(@RequestParam int id, Model model) {
		List<Library> library = repo.findById(id).map(List::of).orElse(List.of());
		model.addAttribute("library",library);
		return "viewBook";
	}
	
	
}
