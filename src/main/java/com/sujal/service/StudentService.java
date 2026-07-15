package com.sujal.service;

import java.util.List;

import com.sujal.entity.Student;

public interface StudentService 
{
	
	Student saveStudent(Student student);
	
	List<Student> getAllStudents();
	
	Student getStudentById(Integer id);
	
	void deleteStudent(Integer id);

}
