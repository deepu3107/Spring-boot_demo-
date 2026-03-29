package com.example.demo;

import com.example.dto.ApiResponse;
import com.example.demo.exception.StudentNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/user")
    public ApiResponse<Map<String, String>> user() {

        Map<String, String> user = Map.of(
                "name", "mani",
                "role", "Java Developer"
        );

        return new ApiResponse<>(
                "success",
                "User fetched successfully",
                user
        );
    }

    @GetMapping("/admin")
    public ApiResponse<Map<String, String>> admin() {

        Map<String, String> admin = Map.of(
                "name", "admin",
                "role", "Admin"
        );

        return new ApiResponse<>(
                "success",
                "Admin fetched successfully",
                admin
        );
    }

    @GetMapping("/student/{id}")
    public ApiResponse<Map<String, String>> getStudent(@PathVariable int id) {

        if (id != 5) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }

        Map<String, String> student = Map.of(
                "id", String.valueOf(id),
                "name", "mani",
                "role", "Java Developer"
        );

        return new ApiResponse<>(
                "success",
                "Student fetched successfully",
                student
        );
    }
}