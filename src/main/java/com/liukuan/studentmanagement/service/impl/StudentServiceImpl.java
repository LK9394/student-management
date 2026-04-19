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

}
