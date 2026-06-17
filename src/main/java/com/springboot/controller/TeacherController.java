package com.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.model.TeacherBean;
import com.springboot.repository.ClassRepository;
import com.springboot.repository.TeacherRepository;
@Controller
@RequestMapping("/teacher")
public class TeacherController {
@Autowired

TeacherRepository tRepo;
@Autowired
ClassRepository cRepo;
@GetMapping("/list")
public String teacherList(Model m) {
	List<TeacherBean> teacherList=tRepo.getAllTeachers();
	m.addAttribute("teacherList",teacherList);
	return "teachers-list";
	
}
@GetMapping("/class-form")
public String formClass(Model m) {
	List<TeacherBean> teacherList=tRepo.getAllTeachers();
	m.addAttribute("teacherList",teacherList);
	return"create-class";
	
}

}

