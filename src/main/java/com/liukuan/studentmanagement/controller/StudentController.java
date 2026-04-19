package com.liukuan.studentmanagement.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.liukuan.studentmanagement.entity.Student;
import com.liukuan.studentmanagement.form.StudentForm;
import com.liukuan.studentmanagement.service.StudentService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/students")
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@GetMapping
	public String list(HttpSession session, Model model) {
		Object loginUser = session.getAttribute("loginUser");
		if (loginUser == null) {
			return "redirect:/";
		}

		List<Student> students = studentService.findAll();
		model.addAttribute("students", students);
		return "student/list";
	}


	@ResponseBody
	@PostMapping("/add")
	public Student add(@RequestBody StudentForm form, HttpSession session) {
		Object loginUser = session.getAttribute("loginUser");
		if (loginUser == null) {
			return null;
		}
	
		Student student = new Student();

		student.setStudentNo(form.getStudentNo());
		student.setName(form.getName());
		student.setGender(form.getGender());
		student.setGrade(form.getGrade());
		student.setMajor(form.getMajor());

		return studentService.add(student);

}

}
