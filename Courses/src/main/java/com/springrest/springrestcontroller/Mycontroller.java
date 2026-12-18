package com.springrest.springrestcontroller;

import com.springrest.springrestdao.CourseDao;
import com.springrest.springrestentites.Course;
import com.springrest.springrestservices.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Mycontroller {
    @Autowired
    private CourseService courseService;


    @GetMapping("/home")
    public String home(){
        return "Welcome to courses application";
    }

    @GetMapping("/courses")
    public List<Course> getAllCourses()
    {
        return this.courseService.getAllCourses();
    }


    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course course)
    {
        return this.courseService.addCourse(course);
    }
    @PutMapping("/courses")
    public Course updateCourse(@RequestBody Course course){
        return this.courseService.updateCourse(course);

    }
    @DeleteMapping("/courses/{courseId}")
    public void deleteCourse(@PathVariable long courseId)
    {
            courseService.deleteCourse(courseId);

    }
    @GetMapping("/course/description/{description}")
    public List<Course> findDescription(@PathVariable String description)
    {
        return this.courseService.getByDescription(description);
    }
    @GetMapping("/course/title/{title}")
    public List<Course>  findTitle(@PathVariable String title)
    {
        return this.courseService.getByTitle(title);
    }
    @GetMapping("/course/descriptionlen/{length}")
    public List<Course>  findDescriptionLength(@PathVariable String length)
    {
        return this.courseService.getByDescriptionLength(Integer.parseInt(length));
    }
    @GetMapping("/course/{courseId}")
    public ResponseEntity<Course> getCourseById(@PathVariable("courseId") long courseId) {
        Course course = courseService.findCourseById(courseId);
        return ResponseEntity.ok(course);
    }

}
