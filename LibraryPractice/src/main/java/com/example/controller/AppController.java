package com.example.controller;

import java.awt.print.Book;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.repository.BookRepository;

@Controller
public class AppController {
	
	@Autowired
	private BookRepository repo;
	
	@GetMapping("/addBook")
	public String openAddBookPage() {
		return "addBook";
	}
	
	@PostMapping("/saveBook")
	public String saveBook(Book book) {
		repo.save(book);
		return "redirect:/viewBook";
	}
	@GetMapping("/viewBook")
	public String viewBook(Model model) {
		List<Book> book = repo.findAll();
		model.addAttribute("book", book);
		return "viewBook";
	}
	@GetMapping("/deleteBook")
	public String deleteBook(@RequestParam int id) {
		repo.deleteById(id);
		return "redirect:/viewBook";
	}
	
	@GetMapping("/editBook")
	public String editBook(@RequestParam int id, Model model) {
		Book book = repo.findById(id).get();
		
		model.addAttribute("book",book);
		return "editbook";
	}
	
	@PostMapping("/updateBook")
	public String updateBook(Book book) {
		repo.save(book);
		return "redirect:/viewBook";
	}
	
	@GetMapping("findById")
	public String findById(@RequestParam int id, Model model) {
		List<Book> book = repo.findById(id).map(List::of).orElse(List.of());
		model.addAttribute("book",book);
		return "viewBook";
	}
	

}
