package com.example.demo;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "student-service",url = "http://localhost:2002")
public interface StudentFeignClient 
{

	@GetMapping("/students/{id}")
    Map getStudentById(@PathVariable Long id);
}
