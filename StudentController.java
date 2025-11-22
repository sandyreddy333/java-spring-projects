package com.example.demoForJpa.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demoForJpa.entity.Student;
import com.example.demoForJpa.repo.StudentRepo;

@RestController  /* To show this class a controller class, that's why we are providing Restcontroller annotation, this will include both controller and response body*/
public class StudentController {  
	@Autowired						
	StudentRepo studentRepo;	
	
	
	/* Let's Create RestFul Web services*/
	@PostMapping("/api/students")			/* To get the details(data) from user, for that we need provide this annotation. PostMapping will invoke the method whenever API was right. In simple whenever http is requesting for this method response, we need annotate that request, for that we are using this annotation */
	public ResponseEntity<Student> saveStudent(@RequestBody Student student) 
	{
		return new ResponseEntity<>(studentRepo.save(student),HttpStatus.CREATED);
	}
	@GetMapping("/api/students")	
	public ResponseEntity<List<Student>> getStudents() 
	{
		return new ResponseEntity<>(studentRepo.findAll(),HttpStatus.OK);
	}
	@GetMapping("/api/students/{id}")	/*path param*/
	public ResponseEntity<Student> getStudent(@PathVariable long id) 
	{
		Optional<Student> student= studentRepo.findById(id);
		if(student.isPresent()) 
		{
			return new ResponseEntity<>(student.get(),HttpStatus.OK);
		}
		else 
		{
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		}
	@PutMapping("/api/students/{id}")	/*path param*/
	public ResponseEntity<Student> updateStudent(@PathVariable long id, @RequestBody Student stud) 
	{
		Optional<Student> student= studentRepo.findById(id);
		if(student.isPresent()) 
		{
			student.get().setStudentName(stud.getStudentName());
			student.get().setStudentEmail(stud.getStudentEmail());
			student.get().setStudentAddress(stud.getStudentAddress());
			return new ResponseEntity<>(studentRepo.save(student.get()),HttpStatus.OK);
		}
		else 
		{
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		}
	
	@DeleteMapping("/api/students/{id}")	/*path param*/
	public ResponseEntity<Void> deleteStudent(@PathVariable long id) 
	{
		Optional<Student> student= studentRepo.findById(id);
		if(student.isPresent()) 
		{
			studentRepo.deleteById(id);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		else 
		{
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		}
	
}
