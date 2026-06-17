package com.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.spring.model.ClassBean;
import com.spring.model.TeacherBean;
import com.springboot.repository.ClassRepository;
import com.springboot.repository.TeacherRepository;
@Controller
@RequestMapping("/class")
public class ClassController {
@Autowired

TeacherRepository tRepo;
@Autowired
ClassRepository cRepo;
@GetMapping("/form")
public ModelAndView  formClass(Model m) {
	List<TeacherBean> teacherList=tRepo.getAllTeachers();
	m.addAttribute("teacherList",teacherList);
	return new ModelAndView("create-class","classObj",new ClassBean());
}

@PostMapping("/create")
public String createClass(@ModelAttribute ("classObj") ClassBean obj) {
int i=0;
obj.setStudentId(7);
i=cRepo.insertClass(obj);
	if(i!=0) {
		return "redirect:list";
	}
	else {
		return "redirect:class-form";
	}
	
	
}
}
