package com.library.management.system.student_library_management_system.controller;

import com.library.management.system.student_library_management_system.model.Student;
import com.library.management.system.student_library_management_system.requestdto.StudentRequestDto;
import com.library.management.system.student_library_management_system.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/student/apis")
public class StudentController {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;

    // SAVE
    @PostMapping("/save")
    public String saveStudent(@RequestBody StudentRequestDto studentRequestDto) {
        return studentService.addStudent(studentRequestDto);
    }

    // FIND BY ID
    @GetMapping("/findById/{id}")
    public Student findStudentById(@PathVariable int id) {
        return studentService.findStudentById(id);
    }

    // FIND BY PAGE
    @GetMapping("/findByPage")
    public Object findAllByPage(@RequestParam int pageNo,
                                @RequestParam int pageSize) {
        return studentService.findAllPage(pageNo, pageSize);
    }

    // FIND ALL
    @GetMapping("/findAll")
    public List<Student> findAll() {
        return studentService.findAll();
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteStudentById(@PathVariable int id) {
        return studentService.deletedById(id);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public String updateStudentPut(@PathVariable int id,
                                   @RequestBody StudentRequestDto studentRequestDto) {
        return studentService.updateStudentPut(id, studentRequestDto);
    }

    // FIND BY EMAIL (exact)
    @GetMapping("/findByEmail")
    public Student getStudentByEmail(@RequestParam String email){
        return studentService.findStudentByEmail(email);
    }

    // FIND BY EMAIL MATCH (LIKE)
    @GetMapping("/findByEmailMatch")
    public List<Student> getStudentByEmailMatch(@RequestParam String email) {
        return studentService.findStudentByEmailMatch(email);
    }

    // FIND BY DEPT
    @GetMapping("/findByDept")
    public List<Student> getStudentByDept(@RequestParam String dept){
        return studentService.findStudentByDept(dept);
    }

    // FIND BY DEPT OR SEM
    @GetMapping("/findByDeptOrSem")
    public List<Student> getStudentByDeptOrSem(@RequestParam String dept,
                                               @RequestParam String sem){
        return studentService.findStudentByDeptOrSem(dept, sem);
    }

    // FIND BY DEPT AND SEM
    @GetMapping("/findByDeptAndSem")
    public List<Student> getStudentByDeptAndSem(@RequestParam String dept,
                                                @RequestParam String sem){
        return studentService.findStudentByDeptAndSem(dept, sem);
    }
}
