package com.library.management.system.student_library_management_system.service;

import com.library.management.system.student_library_management_system.enums.CardStatus;
import com.library.management.system.student_library_management_system.model.Card;
import com.library.management.system.student_library_management_system.model.Student;
import com.library.management.system.student_library_management_system.repository.StudentRepository;
import com.library.management.system.student_library_management_system.requestdto.StudentRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.querydsl.QPageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public String addStudent(StudentRequestDto StudentRequestDto){

        Student student = new Student();
        student.setName(StudentRequestDto.getName());
        student.setEmail(StudentRequestDto.getEmail());
        student.setAddress(StudentRequestDto.getAddress());
        student.setGender(StudentRequestDto.getGender());
        student.setDept(StudentRequestDto.getDept());
        student.setSem(StudentRequestDto.getSem());
        student.setDob(StudentRequestDto.getDob());
        student.setMobile(StudentRequestDto.getMobile());

        Card card = new Card();

        card.setCardStatus(CardStatus.ACTIVE);
        card.setExpiryDate(LocalDate.now().plusYears(3).toString());
        card.setStudent(student);
        student.setCard((card));

        studentRepository.save(student);
        return "Student saved successfully";
    }
    public Student findStudentById(int id){
        Optional<Student> studentOptional = studentRepository.findById(id);
        if(studentOptional.isPresent()){
            return studentOptional.get();
        }else{
            throw new RuntimeException("Student with id : "+id+" is not found");
        }
    }
    public List<Student> findAll(){
        List<Student> studentList = studentRepository.findAll();
        return studentList;
    }

    //if you only do pagination use this
    /*public List<Student> findAllPage(int pageNo, int pageSize){
        List<Student> studentList = studentRepository.findAll(PageRequest.of(pageNo, pageSize)).getContent();
        return studentList;

    }
     */
    //if you do both pagination and sorting use this
    public List<Student> findAllPage(int pageNo, int pageSize){
        List<Student> studentList = studentRepository.findAll(PageRequest.of(pageNo, pageSize, Sort.by("email"))).getContent();
        return studentList;

    }
    public String deletedById(int id){
        studentRepository.deleteById(id);
        return "Student deleted with id : " +id;
    }
    public String updateStudentPut(int id, StudentRequestDto studentRequestDto) {
        Student student = findStudentById(id);
        if (student != null) {
            student.setName(studentRequestDto.getName());
            student.setEmail(studentRequestDto.getEmail());
            student.setAddress(studentRequestDto.getAddress());
            student.setGender(studentRequestDto.getGender());
            student.setDept(studentRequestDto.getDept());
            student.setSem(studentRequestDto.getSem());
            student.setDob(studentRequestDto.getDob());
            student.setMobile(studentRequestDto.getMobile());

            studentRepository.save(student);
            return "Student updated succesfully!";
        }else {
            return "Student not found hence cannot update";
        }
    }

}
