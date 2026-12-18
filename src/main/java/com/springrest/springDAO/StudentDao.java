package com.springrest.springDAO;

import com.springrest.Springentities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface StudentDao extends JpaRepository<Student,Integer> {
        List<Student> findByname(String name);
        List<Student> findByid(int id);

}
