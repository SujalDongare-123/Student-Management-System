package com.sujal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.sujal.entity.Student;
import com.sujal.service.StudentService;

@Controller
public class StudentController {
	
	

	@Autowired
	private StudentService studentService;
	
	
//home page	
	@GetMapping("/")
	public String home()
	{
		return "home";
	}
	
	
//add page 	
	
	@GetMapping("/addStudent")
	public String addStudent(Model model)
	{
		model.addAttribute("student",new Student());
		return "addStudent";
	}
	
	@PostMapping("/saveStudent")
	public String saveStudent(@ModelAttribute Student student)
	{
		System.out.println("ID ="+student.getId());  // for debugging  i use this 
		
		studentService.saveStudent(student);
		
		return "redirect:/students";
	}
	
	
// 	student page 
	
	@GetMapping("/students")
	public String viewStudents(Model model)
	{
		List<Student> studentList=studentService.getAllStudents();
		
		model.addAttribute("students",studentList);
		return "studentList";
	}
	
	
// edit 
	
	@GetMapping("/editStudent/{id}")
	public String editStudent(@PathVariable Integer id,Model model)
	{
		Student student=studentService.getStudentById(id);
		model.addAttribute("student",student);
		return "addStudent";
	}
	
	
	
// delete 
	
	@GetMapping("/deleteStudent/{id}")
	public String deleteStudent(@PathVariable Integer id)
	{
		System.out.println(id+" Delete Student Successfully ");
		studentService.deleteStudent(id);
		
		return "redirect:/students";
	}
	
	
	

}
