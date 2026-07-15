package com.sujal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(nullable = false, length = 50) // nullable =false ,length=50 means name VARCHAR(50) NOT NULL
	private String name;

	@Column(nullable = false, unique = true, length = 100) // email VARCHAR(100) UNIQUE NOT NULL, cannot be inserted
															// twice. Duplicate emails are rejected.
	private String email;

	@Column(nullable = false, length = 50)
	private String course;

	@Column(nullable = false, length = 50)
	private String city;

	
	// student constructor
	public Student() {
		System.out.println("Entering in Student Constructor .......");
	}

	
	// parameterized contructor 
	public Student(Integer id, String name, String email, String course, String city) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.course = course;
		this.city = city;
	}

	
	
	
	// getter and setter method 
	
	
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

}
