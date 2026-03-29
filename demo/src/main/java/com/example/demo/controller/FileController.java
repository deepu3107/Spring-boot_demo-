package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
public class FileController {

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file) {

        // ✅ check empty file
        if (file.isEmpty()) {
            return "Please select file to upload";
        }

        try {
            String fileName = file.getOriginalFilename();

            String path = "C:/uploads/" + fileName;

            File dest = new File(path);

            file.transferTo(dest);

            return "File uploaded successfully: " + fileName;

        } catch (IOException e) {
            return "File upload failed";
        }
    }
}