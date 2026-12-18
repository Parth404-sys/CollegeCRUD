package com.springrest;

import com.springrest.SpringDTO.CourseDto;
import com.springrest.SpringResponse.studentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "course-service",
        url = "${course.service.url:http://localhost:8081}"
)
public interface Feignclient {
    @GetMapping("/courses")
    List<CourseDto> getCourses();

    @GetMapping("/course/{id}")
    CourseDto getCoursesById(@PathVariable("id") Integer courseId);




}
