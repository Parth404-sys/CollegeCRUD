package com.springrest.springrestcontroller;

import com.springrest.SpringDTO.CourseDto;
import com.springrest.SpringResponse.studentResponse;
import com.springrest.Springentities.Student;
import com.springrest.springDAO.StudentDao;
import com.springrest.springrestservices.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Student")
public class StudentController  {
    @Autowired
    private StudentService StudentService;

    @GetMapping("/home")
    @Operation(summary = "Hi i am parth",description="Spring api ui")
    public String home(){
        return "Welcome to Students application";
    }

    @GetMapping("/alldetails")
    public List<Student> getAllStudents()
    {
        return this.StudentService.getAllStudents();
    }


    @PostMapping("/addstudent")
    public Student addstudents(@RequestBody Student student )
    {
        return this.StudentService.addStudent(student);
    }
    @PutMapping("/updatestudent")
    public Student updateStudent(@RequestBody Student Student){
        return this.StudentService.updateStudent(Student);

    }
    @DeleteMapping("/deletestudent/{StudentId}")
    public void deleteStudent(@PathVariable int StudentId)
    {
        StudentService.deletestudentdetails(StudentId);

    }

    @GetMapping("/findTitle/{name}")
    public List<Student>  findTitle(@PathVariable String name)
    {
        return this.StudentService.findByname(name);
    }
    @GetMapping("/id/{StudentId}")
    public List<Student> getStudentById(@PathVariable int StudentId)
    {
        return this.StudentService.findByid(StudentId);
    }
//    @GetMapping("/Student/Alldetails/{StudentId}")
//    public studentResponse getStudentdetails(@PathVariable Integer StudentId)
//    {
//        return StudentService.Alldetails(StudentId);
//    }
    @GetMapping("/courses")
    public List<CourseDto>getCourses()
    {
        return this.StudentService.getCourses();
    }
    @GetMapping("/stdid/{id}/courses")
    public studentResponse getCourses(@PathVariable Integer id)
    {
        return StudentService.Getcoursesbystudent(id);
    }

}
