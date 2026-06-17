package com.springboot.repository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.ClassBean;



@Repository
public class ClassRepository {
	
	
	@Autowired
	JdbcTemplate jdbc;
	
	
	public  int insertClass( ClassBean obj) {
		int i=0;
		String sql="insert into class(teacher_id,student_id) values (?,?)";
		for(Integer teacherId : obj.getTeacherId()) {

		i=jdbc.update(sql,
				teacherId,
				obj.getStudentId());
		
		}
		return i;	
}
}
