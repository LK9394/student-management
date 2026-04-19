package com.liukuan.studentmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.liukuan.studentmanagement.entity.SysUser;
import com.liukuan.studentmanagement.service.SysUserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	private final SysUserService sysUserService;

	public HomeController(SysUserService sysUserService) {
		this.sysUserService = sysUserService;
	}

	@GetMapping("/")
	public String loginPage() {
		return "login";
	}

	@PostMapping("/doLogin")
	public String doLogin(@RequestParam String username, @RequestParam String password, HttpSession session,
			Model model) {

		SysUser user = sysUserService.login(username, password);
	    if (user == null) {
	        model.addAttribute("error", "账号或者密码不正确");
	        return "login";
	    }

		session.setAttribute("loginUser", user);
		return "redirect:/home";
	}

	@GetMapping("/home")
	public String home(HttpSession session) {
		Object loginUser = session.getAttribute("loginUser");
		if (loginUser == null) {
			return "redirect:/";
		}
		return "home";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
}
