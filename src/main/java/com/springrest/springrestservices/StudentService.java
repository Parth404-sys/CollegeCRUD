package com.springrest.springrestservices;

import com.springrest.SpringDTO.CourseDto;
import com.springrest.SpringResponse.studentResponse;
import com.springrest.Springentities.Student;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();

    Student findstudent(int id);

    Student addStudent(Student student);

    Student updateStudent(Student student);




    void deletestudentdetails(int id);

    List<Student> findByname(String name);
    List<Student> findByid(int id);

//    studentResponse Alldetails(Integer id);
    studentResponse Getcoursesbystudent(Integer id);
    List<CourseDto> getCourses();



}
