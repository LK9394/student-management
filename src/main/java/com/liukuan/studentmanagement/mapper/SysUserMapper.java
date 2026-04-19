package com.liukuan.studentmanagement.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.liukuan.studentmanagement.entity.SysUser;

@Mapper
public interface SysUserMapper {
	SysUser findByUsername(String username);
}
