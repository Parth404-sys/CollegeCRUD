package com.springrest.springrestservices;

import com.springrest.springrestentites.Course;
import java.util.List;

public interface CourseService {



    List<Course> getAllCourses();

    Course findcourse(long courseId);

    Course addCourse(Course course);

    Course updateCourse(Course course);




    void deleteCourse(long courseId);

    List<Course> getByTitle(String title);

    List<Course> getByDescription(String description);

    List<Course> getByDescriptionAndTitle(String description, String title);

    List<Course> getByDescriptionLength(int length);


    Course findCourseById(long courseId);


}