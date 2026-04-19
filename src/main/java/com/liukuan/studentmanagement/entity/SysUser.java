package com.liukuan.studentmanagement.entity;

public class SysUser {

	private Long id;
	private String username;
	private String password;
	private String nickname;
	private Boolean enabled;

	public SysUser() {
	}

	public SysUser(Long id, String username, String password, String nickname, Boolean enabled) {
		this.id = id;
		this.username = username;
		this.password = password;
		this.nickname = nickname;
		this.enabled = enabled;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getNickname() {
		return nickname;
	}

	public void setNickname(String nickname) {
		this.nickname = nickname;
	}

	public Boolean getEnabled() {
		return enabled;
	}

	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}

}
