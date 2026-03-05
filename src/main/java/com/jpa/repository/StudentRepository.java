package com.jpa.repository;

import org.springframework.data.repository.CrudRepository;

import com.jpa.entity.Student;

public interface StudentRepository extends CrudRepository<Student,Integer> 
{
  
}
