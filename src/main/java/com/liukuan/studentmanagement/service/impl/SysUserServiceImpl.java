package com.liukuan.studentmanagement.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.liukuan.studentmanagement.entity.SysUser;
import com.liukuan.studentmanagement.mapper.SysUserMapper;
import com.liukuan.studentmanagement.service.SysUserService;

@Service
public class SysUserServiceImpl implements SysUserService {

	private final SysUserMapper sysUserMapper;
	private final PasswordEncoder passwordEncoder;

	public SysUserServiceImpl(SysUserMapper sysUserMapper, PasswordEncoder passwordEncoder) {
		this.sysUserMapper = sysUserMapper;
		this.passwordEncoder = passwordEncoder;
	}

	public SysUser findByUsername(String username) {
		return sysUserMapper.findByUsername(username);
	}

	@Override
	public SysUser login(String username, String password) {
	    SysUser user = sysUserMapper.findByUsername(username);
	    if (user == null) {
	        return null;
	    }

	    if (!passwordEncoder.matches(password, user.getPassword())) {
	        return null;
	    }

	    return user;
	}
}
