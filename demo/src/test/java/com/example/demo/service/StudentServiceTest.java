package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    StudentRepository studentRepository;   // Fake DB

    @InjectMocks
    StudentService studentService;         // Real service

    @Test
    void testGetAllStudents() {

        // ✅ GIVEN
        Student student = new Student();
        student.setId(1);
        student.setName("Mani");

        List<Student> list = new ArrayList<>();
        list.add(student);

        when(studentRepository.findAll()).thenReturn(list);

        // ✅ WHEN
        List<Student> result = studentService.getAllStudents();

        // ✅ THEN
        assertEquals(1, result.size());
        assertEquals("Mani", result.get(0).getName());
    }
}