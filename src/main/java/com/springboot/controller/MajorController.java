package com.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.spring.model.MajorBean;
import com.springboot.repository.MajorRepository;


@Controller
@RequestMapping("/major")
public class MajorController {
	@Autowired
	private MajorRepository mRepo;
	@GetMapping("/form")
public ModelAndView showForm() {
	return new ModelAndView("create-major","majorObj",new MajorBean());
}
	@PostMapping("/create")
	public String createMajor(@ModelAttribute("majorObj")MajorBean obj,Model m) {
	int i=mRepo.insertMajor(obj);
	if(i!=0) {
        return "redirect:list";
        
		}else{
			m.addAttribute("fail","insert fail");
			return "redirect:form";
		}
	
		//m.addAttribute("majorObj",obj);
	//return "major-info";
}
	@GetMapping("/list")
	public String showAllMajors(Model m) {
		//mRepo.getAllMajors();
		List<MajorBean> list =mRepo.getAllMajors();
		m.addAttribute("majorList",list);
	return "major-list";
	}
	@GetMapping("/getbyid")
	public ModelAndView getById(@RequestParam("id")Integer majorId) {
	MajorBean obj= mRepo.getbyMajorId(majorId);
	return new ModelAndView("major-edit","majorObj",obj);
	}
	@PostMapping("/update")
	public String updateMajor(@ModelAttribute("majorObj")MajorBean obj,Model m) {
	int i=mRepo.updateMajor(obj);
	if(i!=0) {
        return "redirect:list";
        
		}else{
			m.addAttribute("fail","update fail");
			return "major-edit";
		}
}
	@GetMapping("/delete")
	public String deleteMajor(@RequestParam("id")int id) {
		int i=mRepo.deleteMajor(id);
	        return "redirect:list";
	        
			
	}
}
