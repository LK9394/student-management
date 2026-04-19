package com.liukuan.studentmanagement.service;

import java.util.List;

import com.liukuan.studentmanagement.entity.Student;

public interface StudentService {
	List<Student> findAll();

	Student add(Student student);
}
