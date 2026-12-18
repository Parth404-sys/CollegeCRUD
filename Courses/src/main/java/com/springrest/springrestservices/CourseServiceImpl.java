package com.springrest.springrestservices;

import java.util.List;

import com.springrest.springrestdao.CourseDao;
import com.springrest.springrestentites.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseDao courseDao;


    public CourseServiceImpl() {
    }

    @Override
    public List<Course> getAllCourses() {
        return courseDao.findAll();
    }

    @Override
    public Course findcourse(long courseId) {
        return courseDao.findById(courseId).orElse(null);
    }

    @Override
    public Course addCourse(Course course) {
        courseDao.save(course);
        return course;
    }

    @Override
    public Course updateCourse(Course course) {
        courseDao.save(course);
        return course;
    }

    @Override
    public void deleteCourse(long courseId) {
        Course delete = courseDao.findById(courseId).orElse(null);
        if(delete != null) {
            courseDao.delete(delete);
        }
    }
    @Override
    public List<Course> getByTitle(String title) {
        return courseDao.findByTitle(title);
    }

    @Override
    public List<Course> getByDescription(String description) {
        return courseDao.findByDescription(description);
    }

    @Override
    public List<Course> getByDescriptionAndTitle(String description, String title) {
        return courseDao.findByDescriptionAndTitle(description, title);
    }
    @Override
    public List<Course> getByDescriptionLength(int length) {
        return courseDao.findByDescriptionLength(length);
    }

    @Override
    public Course findCourseById(long courseId) {
        return courseDao.findCourseById(courseId);
    }


}

