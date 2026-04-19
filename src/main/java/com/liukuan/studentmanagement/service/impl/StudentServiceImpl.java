package com.liukuan.studentmanagement.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.liukuan.studentmanagement.entity.Student;
import com.liukuan.studentmanagement.mapper.StudentMapper;
import com.liukuan.studentmanagement.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	private final StudentMapper studentMapper;

	public StudentServiceImpl(StudentMapper studentMapper) {
		this.studentMapper = studentMapper;

	}

	@Override
	public List<Student> findAll() {
		return studentMapper.findAll();
	}

	@Override
	public Student add(Student student) {
		if (student == null) {
			throw new IllegalArgumentException("学生信息不能为空");
		}

		if (student.getStudentNo() == null || student.getStudentNo().trim().isEmpty()) {
			throw new IllegalArgumentException("学号不能为空");
		}

		if (student.getName() == null || student.getName().trim().isEmpty()) {
			throw new IllegalArgumentException("姓名不能为空");
		}

		student.setStudentNo(student.getStudentNo().trim());
		student.setName(student.getName().trim());

		Student exists = studentMapper.findByStudentNo(student.getStudentNo());
		if (exists != null) {
			throw new IllegalArgumentException("学号已存在");
		}

		studentMapper.insert(student);
		return student;
	}

}
