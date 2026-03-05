package com.jpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.jpa.entity.Student;
import com.jpa.repository.StudentRepository;
@Component
public class StudentService 
{
	
	@Autowired   
  private StudentRepository repository;
	
	//fetching all data
	public List<Student> getalldata()
	{
		List<Student>list = (List<Student>) this.repository.findAll();
		return list;
	}
	//fetching single data 
	public Student getbyid(int id)
	{
		
	return this.repository.findById(id).orElse(null);	
	}
	//adding new data
	public Student addstudent(Student student)
	{
		Student st = this.repository.save(student);
		return st;
	}
	//deleting data
	public void deletestudent(int id)
	{
	  this.repository.deleteById(id);//deletebyid does not return anything the return type is always void
	}
	//update
	public Student updatestudent(Student student, int id)
	{
		return this.repository.save(student);//save and update method works same
	}
}
