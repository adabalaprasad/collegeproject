package com.example.demo;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class MarksService {

    @Autowired
    MarksRepo repo;

    @Autowired
    RestTemplate restTemplate;
    
    
    @Autowired
    StudentFeignClient client;

    @CircuitBreaker(name="studentService",fallbackMethod = "fallback")
    public MarksDTO saveMarks(Long studentId, MarksDTO dto) 
    {

        // String url = "http://localhost:2002/students/" + studentId;

       // Map student = restTemplate.getForObject(url, Map.class);

    	Map student=client.getStudentById(studentId);
    	
        if (student != null) {

            Marks marks = new Marks();
            marks.setSubject(dto.getSubject());
            marks.setScore(dto.getScore());
            marks.setStudentId(studentId);
            marks.setStudentName(dto.getName());

            repo.save(marks);
            
            MarksDTO dt=new MarksDTO(marks.getSubject(),marks.getScore(),marks.getStudentName());
            
            return dt;

        } else {
            throw new RuntimeException("Student not found");
        }
    }
    
    public MarksDTO fallback(Long studentId, MarksDTO dto, Exception e)
    {
        System.out.println("Fallback executed because student service is down");

        MarksDTO mark = new MarksDTO();
        mark.setName("Student service down");

        return mark;
    }
}