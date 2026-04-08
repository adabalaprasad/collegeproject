package com.example.demo;

public class StudentDTO 
{

	private String name;
	private String email;
	private String grade;
	
	public StudentDTO(String name, String email, String grade) {
		super();
		this.name = name;
		this.email = email;
		this.grade = grade;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	
	
}
