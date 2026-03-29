package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    @Cacheable("students")
    public List<Student> getAllStudents() {
        System.out.println("Fetching from DB...");
        return repository.findAll();
    }

    @CacheEvict(value = "students", allEntries = true)
    public Student saveStudent(Student student){
        return repository.save(student);
    }

    @CacheEvict(value = "students", allEntries = true)
    public Student updateStudent(Student student){
        return repository.save(student);
    }

    @CacheEvict(value = "students", allEntries = true)
    public void deleteStudent(int id){
        repository.deleteById(id);
    }
}