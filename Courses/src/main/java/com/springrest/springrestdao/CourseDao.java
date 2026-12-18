package com.springrest.springrestdao;

import com.springrest.springrestentites.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseDao extends JpaRepository<Course, Long>
{
    List<Course> findByTitle(String title);
    List<Course> findByDescription(String description);

    List<Course> findByDescriptionAndTitle(String description, String title);

    @Query("Select c From Course c WHERE LENGTH(c.description) >= ?1")
    List<Course> findByDescriptionLength(int length);


    Course findCourseById(long id);
}
