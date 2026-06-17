package com.springboot.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.UserBean;

@Repository
public class UserRepository {
	@Autowired
	JdbcTemplate jdbc;
	public int saveUser(UserBean user) {
		int i=0;
		String sql="insert into users(name,email,password,image_path)values(?,?,?,?)";
		i=jdbc.update(sql,
				user.getName(),
				user.getEmail(),
				user.getPassword(),
				user.getImagePath()
				);
		
	return i;
	}
	public int updateUser(UserBean user) {
		int i=0;
		String  sql="update users set name=?,email=?,image_path=? where id=?";
		i=jdbc.update(sql,
				user.getName(),
				user.getEmail(),
				user.getId(),
				user.getImagePath()
				);
		
	return i;
	}

	}


