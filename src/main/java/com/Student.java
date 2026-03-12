package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component("student")
public class Student {
	
	@Value("${id}")
	private int studentId;
	@Value("${name}")
	private String name;
	
	private Address address;

	public Student() {
		System.out.println("Constructor is called");
		
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Address getAddress() {
		return address;
	}

	@Autowired
	public void setAddress(Address address) {
		this.address = address;
	}

	public Student(int studentId, String name, Address address) {
		super();
		this.studentId = studentId;
		this.name = name;
		this.address = address;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", name=" + name + ", address=" + address + "]";
	}
	
	@PostConstruct
	public void testingPostConstruct() {
		System.out.println("Post Construct is called");
		
	}
	
	
	
	






	
	
			
}
