package com.example.demo;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController 
{

	@Autowired
	StudentService service;
	
	@Autowired
	StudentRepo repo;
	
	@PostMapping("/")
	public String saveData(@RequestBody StudentDTO dto)
	{
		StudentDTO save=service.saveData(dto);
		return "Successfully saved";
	}
	
	@GetMapping("/getstudent")
	public List<Student> getStudents()
	{
		
	List<Student> data=	repo.findAll();
	
	return data;
	}
	
	@GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) 
	{
        return repo.findById(id).orElse(null);
    }
}
