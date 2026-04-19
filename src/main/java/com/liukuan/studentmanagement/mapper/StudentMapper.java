package com.liukuan.studentmanagement.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.liukuan.studentmanagement.entity.Student;

@Mapper
public interface StudentMapper {
    List<Student> findAll();

	int insert(Student student);

	Student findByStudentNo(String studentNo);
}