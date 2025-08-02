package com.nec.controller;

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

import com.nec.entity.Student;
import com.nec.repository.StudentRepository;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentRepository repo;
	
	@PostMapping
	public Student save(@RequestBody Student student) {
		return repo.save(student);
	}
	
	@GetMapping
	public List<Student> getAll(){
		return repo.findAll();
	}
	
	@GetMapping("/{id}")
	public Student getById( @PathVariable("id") Long id) {
		return repo.findById(id).orElse(null);
	}
	
	@PutMapping("/{id}")
	public Student update(@RequestBody Student student,@PathVariable Long id) {
		student.setId(id);
		return repo.save(student);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		repo.deleteById(id);
	}
}
