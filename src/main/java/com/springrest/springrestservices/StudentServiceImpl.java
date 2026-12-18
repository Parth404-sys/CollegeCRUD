package com.springrest.springrestservices;

import com.springrest.Feignclient;
import com.springrest.SpringDTO.CourseDto;
import com.springrest.SpringResponse.studentResponse;
import com.springrest.Springentities.Student;
import com.springrest.springDAO.StudentDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.http.HttpStatus;
import java.util.List;
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    StudentDao studentDao;

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    private Feignclient feignclient;

    @Override
    public List<Student> getAllStudents() {
        return  studentDao.findAll();
    }

    @Override
    public Student findstudent(int id) {
        return studentDao.findById(id).get();
    }

    @Override
    public Student addStudent(Student student) {
        Student s = studentDao.save(student);
        return s;
    }

    @Override
    public Student updateStudent(Student student) {
        return studentDao.save(student);
    }

    @Override
    public void deletestudentdetails(int id) {
        studentDao.deleteById(id);

    }

    @Override
    public List<Student> findByname(String name) {
        return studentDao.findByname(name);

    }
    @Override
    public List<Student> findByid(int id) {
        return studentDao.findByid(id);
    }



    public List<CourseDto> getCourses(){
        return feignclient.getCourses();
    }
    public studentResponse Getcoursesbystudent(Integer id) {
        Student student = studentDao.findById(id).orElse(null);

        CourseDto course = feignclient.getCoursesById(student.getCourseId());



        return studentResponse.builder().student(student).course(course).build();
    }
}
