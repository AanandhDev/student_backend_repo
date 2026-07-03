package com.student.studentapp;

import java.util.List;
import com.student.studentapp.Student;

public interface StudentService {

    Student save(Student student);

    List<Student> getAll();

    Student update(Long id, Student student);

    void delete(Long id);

    Student getById(Long id);

}