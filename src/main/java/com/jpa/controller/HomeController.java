package com.jpa.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jpa.entity.Student;
import com.jpa.service.StudentService;

@RestController
public class HomeController 
{
	@Autowired
	private StudentService studentservice;
	
	@GetMapping("/student")
  public Student getallstudent()
  {
		
		  Student s1 = new Student(); 
		  s1.setName("tom");
		  s1.setBranch("cs");
		  System.out.println(s1);//this will print the output in our console return s1	 
		return s1;	
  }
	
	@GetMapping("/all")
	public List<Student> disp()
	{
		return this.studentservice.getalldata();
	}
	@GetMapping("/single/{id}")
	public Student run(@PathVariable("id")int id)
	{
		 Student s =this.studentservice.getbyid(id);
		 System.out.println(s);
		 return s;
	}
	@PostMapping("/create")
	public Student createnewstudent(@RequestBody Student student)
	{
		Student result =this.studentservice.addstudent(student);
		return result;
	}
	@PutMapping("/update/{id}")
	public Student updatestudent(@RequestBody Student student ,@PathVariable("id") int id)
	{
		Student stu = this.studentservice.updatestudent(student,id);
		System.out.println("updated student " +stu);
		return stu;
	}
	@DeleteMapping("/delete/{did}")
	public void deletestudent(@PathVariable("did") int id)
	{
		this.studentservice.deletestudent(id);
		System.out.println("deleted student " +id);
	}
}
