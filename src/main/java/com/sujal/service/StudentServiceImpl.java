package com.sujal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sujal.entity.Student;
import com.sujal.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	
	//Constructor Injection   
	
	private final  StudentRepository repository;
	
	public StudentServiceImpl(StudentRepository repository) {
		this.repository = repository;
	}   

	@Override
	public Student saveStudent(Student student) {
		Student save = repository.save(student);
		return save;
	}

	@Override
	public List<Student> getAllStudents() {
		
		List<Student> all = repository.findAll();
		
		return all;
	}

	@Override
	public Student getStudentById(Integer id) {
		Optional<Student> byId = repository.findById(id);
		
		return byId.orElse(null);
	}

	@Override
	public void deleteStudent(Integer id) {
		
		if(repository.existsById(id))
		{
		
		repository.deleteById(id);
		}
		else
		{
			System.out.println("Student does not exist ......");
		}
	}

}
