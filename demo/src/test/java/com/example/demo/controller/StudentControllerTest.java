package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.util.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
@AutoConfigureMockMvc(addFilters = false) // disables security filters
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentRepository studentRepository; // Mock repository

    @MockBean
    private JwtUtil jwtUtil; // Mock JwtUtil to avoid bean errors

    @Test
    void testGetStudents() throws Exception {
        // Mock a student
        Student student = new Student();
        student.setId(1);
        student.setName("Mani");

        // Mock repository method
        when(studentRepository.findAll()).thenReturn(Arrays.asList(student));

        // Perform GET request
        mockMvc.perform(get("/students")
                        .contentType("application/json"))
                .andExpect(status().isOk());
    }
}