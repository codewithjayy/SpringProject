package com.spring.ty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.ty.repository.StudentRepo;
import com.spring.ty.response.APIResponse;
import com.spring.ty.entity.Student;

@RestController
@RequestMapping("/student")
public class StudentController {

	
	@Autowired
	private StudentRepo s;
	
	@PostMapping
	public ResponseEntity<APIResponse<Student>> insertData(@RequestBody Student s1){
		
		s.save(s1);
		APIResponse<Student>a = new APIResponse<>();
		a.setData(s1);
		a.setMessage("inserted");
		a.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<APIResponse<Student>>(a, HttpStatus.OK);
		
		
	}
}
