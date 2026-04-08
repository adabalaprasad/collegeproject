package com.example.demo;

public class MarksDTO 
{

	private String subject;
    private Integer score;
    private String name;
    
	public MarksDTO() {
		super();
	}
	public MarksDTO(String subject, Integer score) {
		super();
		this.subject = subject;
		this.score = score;
	}
	
	public MarksDTO(String subject, Integer score, String name) {
		super();
		this.subject = subject;
		this.score = score;
		this.name = name;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public Integer getScore() {
		return score;
	}
	public void setScore(Integer score) {
		this.score = score;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
    
    
}
