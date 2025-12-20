package com.library.management.system.student_library_management_system.service;

import com.library.management.system.student_library_management_system.enums.CardStatus;
import com.library.management.system.student_library_management_system.model.Card;
import com.library.management.system.student_library_management_system.model.Student;
import com.library.management.system.student_library_management_system.repository.StudentRepository;
import com.library.management.system.student_library_management_system.requestdto.StudentRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // SAVE STUDENT
    public String addStudent(StudentRequestDto dto) {

        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setAddress(dto.getAddress());
        student.setGender(dto.getGender());
        student.setDept(dto.getDept());
        student.setSem(dto.getSem());
        student.setDob(dto.getDob());
        student.setMobile(dto.getMobile());

        Card card = new Card();
        card.setCardStatus(CardStatus.ACTIVE);
        card.setExpiryDate(LocalDate.now().plusYears(3).toString());
        card.setStudent(student);

        student.setCard(card);

        studentRepository.save(student);
        return "Student saved successfully";
    }

    // FIND BY ID
    public Student findStudentById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student with id " + id + " not found"));
    }

    // FIND ALL
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    // PAGINATION + SORTING
    public List<Student> findAllPage(int pageNo, int pageSize) {
        return studentRepository
                .findAll(PageRequest.of(pageNo, pageSize, Sort.by("email")))
                .getContent();
    }

    // DELETE
    public String deletedById(int id) {
        findStudentById(id);
        studentRepository.deleteById(id);
        return "Student deleted with id : " + id;
    }

    // UPDATE
    public String updateStudentPut(int id, StudentRequestDto dto) {

        Student student = findStudentById(id);

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setAddress(dto.getAddress());
        student.setGender(dto.getGender());
        student.setDept(dto.getDept());
        student.setSem(dto.getSem());
        student.setDob(dto.getDob());
        student.setMobile(dto.getMobile());

        studentRepository.save(student);
        return "Student updated successfully";
    }

    // FIND BY EMAIL (EXACT)
    public Student findStudentByEmail(String email){
        return studentRepository.findStudentByEmail(email); // returns null if not found
    }

    // FIND BY EMAIL MATCH (LIKE)
    public List<Student> findStudentByEmailMatch(String email){

        if (email == null || email.trim().length() < 2) {
            return List.of(); // prevents 500 error
        }

        return studentRepository.findStudentByEmailMatch(email);
    }

    public List<Student> findStudentByDept(String dept){
        return studentRepository.findStudentByDept(dept);
    }

    public List<Student> findStudentByDeptOrSem(String dept, String sem){
        return studentRepository.findStudentByDeptOrSem(dept, sem);
    }

    public List<Student> findStudentByDeptAndSem(String dept, String sem){
        return studentRepository.findStudentByDeptAndSem(dept, sem);
    }
}
