package com.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
  private int sid;
  private String name;
  private String branch;
  
	
	  public Student(int sid, String name, String branch) 
	  { 
		  super(); 
		  this.sid =sid; 
		  this.name = name;
		  this.branch = branch; 
	 }
public Student() {
	super();
	// TODO Auto-generated constructor stub
}

public int getSid() {
	return sid;
}
public void setSid(int sid) {
	this.sid = sid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getBranch() {
	return branch;
}
public void setBranch(String branch) {
	this.branch = branch;
}
@Override
public String toString() {
	return "Student [sid=" + sid + ", name=" + name + ", branch=" + branch + "]";
}
  
}
