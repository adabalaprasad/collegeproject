package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService 
{
	
	@Autowired
	StudentRepo repo;

	public StudentDTO saveData(StudentDTO dto)
	{
		Student student=new Student();
		student.setName(dto.getName());
		student.setEmail(dto.getEmail());
		student.setGrade(dto.getGrade());
		
		repo.save(student);
		
		StudentDTO da=new StudentDTO(student.getName(),student.getEmail(),student.getGrade());
		
		return da;
	}
}
