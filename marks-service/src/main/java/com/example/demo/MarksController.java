package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/marks")
public class MarksController 
{
	
	@Autowired
	MarksService service;


	@PostMapping("/save/{studentId}")
    public MarksDTO saveMarks(@PathVariable Long studentId,
                              @RequestBody MarksDTO dto) {

        return service.saveMarks(studentId, dto);
    }
	
}
