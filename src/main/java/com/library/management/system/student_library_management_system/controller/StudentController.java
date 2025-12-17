package com.library.management.system.student_library_management_system.controller;

import com.library.management.system.student_library_management_system.model.Student;
import com.library.management.system.student_library_management_system.requestdto.StudentRequestDto;
import com.library.management.system.student_library_management_system.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student/apis")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    public String saveStudent(@RequestBody StudentRequestDto studentRequestDto){

        return studentService.addStudent(studentRequestDto);

    }
    @GetMapping("/findById/{id}")
    public Object findStudentById(@PathVariable int id) {
        try {
            Student student = studentService.findStudentById(id);
            return student;
        } catch (Exception e) {
            System.out.println("Eception occured : " + e.getMessage());
            return "Eception occured : " + e.getMessage();
        }
    }

    @GetMapping("/findByPage")
    public List<Student> findAllByPage(@RequestParam int pageNo, @RequestParam int pageSize){
        List<Student> studentList = studentService.findAllPage(pageNo, pageSize);
        return studentList;
    }

    @GetMapping("/findAll")
    public List<Student> findAll(){
        List<Student> studentsList = studentService.findAll();
        return studentsList;
    }
    @DeleteMapping("/delete/{id}")
    public String deleteStudentById(@PathVariable int id){
        String response = studentService.deletedById(id);
        return response;
    }
    @PutMapping("/update/{id}")
    public String updateStudentPut(@PathVariable int id, @RequestBody StudentRequestDto studentRequestDto){
       String response =  studentService.updateStudentPut(id, studentRequestDto);
        return response;
    }
}
