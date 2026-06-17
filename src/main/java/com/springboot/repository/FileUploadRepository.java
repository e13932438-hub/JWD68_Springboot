package com.springboot.repository;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.spring.model.StudentBean;

@Repository
public class FileUploadRepository {

    @Autowired
    JdbcTemplate jdbc;

    // INSERT
    public int upload(StudentBean user) {
        String sql = "INSERT INTO studentid(name, email, image_path) VALUES (?, ?, ?)";
        return jdbc.update(sql,
        		user.getName(),
        		user.getEmail(),
        		user.getImagePath());
    }

    // SELECT ALL
    public List<StudentBean> findAll() {
        String sql = "SELECT * FROM studentid";
        return jdbc.query(sql,
        		(rs, row) -> {
            StudentBean s = new StudentBean();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setEmail(rs.getString("email"));
            s.setImagePath(rs.getString("image_path"));
            return s;
        });
    }

    // SELECT ONE
    public StudentBean findById(int id) {
        String sql = "SELECT * FROM studentid WHERE id = ?";
        return jdbc.queryForObject(sql,
        		(rs, row) -> {
            StudentBean s = new StudentBean();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setEmail(rs.getString("email"));
            s.setImagePath(rs.getString("image_path"));
            return s;
        },id);
    }

    // UPDATE
    public int update(StudentBean user) {
        String sql = "UPDATE studentid SET name=?, email=?, image_path=? WHERE id=?";
        return jdbc.update(sql,
        		user.getName(),
        		user.getEmail(),
        		user.getImagePath(),
        		user.getId());
    }
    
}