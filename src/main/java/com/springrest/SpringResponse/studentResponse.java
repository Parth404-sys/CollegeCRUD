package com.springrest.SpringResponse;

import com.springrest.SpringDTO.CourseDto;
import com.springrest.Springentities.Student;
import lombok.*;


@Data
    @Builder
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public class studentResponse {

        private Student student;
        // Include the CourseDto object here
        private CourseDto course;


    public void setCourseDto(CourseDto courseDto) {
        this.course = courseDto;
    }

    public void setCourseId(Integer courseId) {
        if (this.course == null) {
            this.course = new CourseDto();
        }
        this.course.setId(courseId);
    }


}

