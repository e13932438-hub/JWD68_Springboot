package com.springboot.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
@Controller

public class IndexController {
	@GetMapping("/")
	public String showHomePage() {
		return "index";
	}
		
@GetMapping("/index")
public String showIndex(Model m) {
	m.addAttribute("message","Springboot");
	m.addAttribute("today",LocalDate.now());
	m.addAttribute("today_date",new Date());
	return "index";
}
@GetMapping("/form")
public String showMajorPage() {
	return "create-major";
}
@GetMapping("/users_list")
public String showUsers(Model m) {
	List<String> users = new ArrayList<String>();
	users.add("Su Su");
	users.add("Aye");
	users.add("Thu");
	m.addAttribute("users_list",users);
	return "users_list";

}}
