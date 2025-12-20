package com.library.management.system.student_library_management_system.repository;

import com.library.management.system.student_library_management_system.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    // ---------- FIND BY EMAIL (EXACT) ----------
    @Query(nativeQuery = true, value = "select * from student where email = :inputEmail")
    Student findStudentByEmail(@Param("inputEmail") String inputEmail);

    // ---------- FIND BY EMAIL MATCH (LIKE) ----------
    @Query("SELECT s FROM Student s WHERE s.email LIKE %:email%")
    List<Student> findStudentByEmailMatch(@Param("email") String email);

    // ---------- FIND BY DEPT ----------
    @Query(nativeQuery = true, value = "select * from student where dept = :inputDept")
    List<Student> findStudentByDept(@Param("inputDept") String inputDept);

    // ---------- FIND BY DEPT OR SEM ----------
    @Query(nativeQuery = true,
            value = "select * from student where dept = :inputDept or sem = :inputSem")
    List<Student> findStudentByDeptOrSem(@Param("inputDept") String inputDept,
                                         @Param("inputSem") String inputSem);

    // ---------- FIND BY DEPT AND SEM ----------
    @Query(nativeQuery = true,
            value = "select * from student where dept = :inputDept and sem = :inputSem")
    List<Student> findStudentByDeptAndSem(@Param("inputDept") String inputDept,
                                          @Param("inputSem") String inputSem);
}

