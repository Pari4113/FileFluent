package com.filefluent.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class FileController {

    private static final String UPLOAD_FOLDER = "C:/FileFluent/backend/backend/UploadedDocs/";

    @PostMapping("/api/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {

        if (file.isEmpty()){
            return ResponseEntity.badRequest().body("No file selected");
        }

        String fileName = file.getOriginalFilename();

        File UPLOADED_FOLDER = new File(UPLOAD_FOLDER);
        if (!UPLOADED_FOLDER.exists()){
            UPLOADED_FOLDER.mkdir();
        }

        File Destination = new File(UPLOAD_FOLDER + fileName);
        file.transferTo(Destination);

        return ResponseEntity.ok("File Uploaded Successfully");

    }
}