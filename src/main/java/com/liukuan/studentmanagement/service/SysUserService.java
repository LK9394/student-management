package com.liukuan.studentmanagement.service;

import com.liukuan.studentmanagement.entity.SysUser;

public interface SysUserService {
	SysUser login(String username, String password);
}
