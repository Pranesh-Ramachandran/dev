package com.example.demo.Controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entitty.FileUpload;
import com.example.demo.Repository.FileUploadRepository;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {
    @Autowired
    private FileUploadRepository fileUploadRepository;

    @GetMapping
    public List<FileUpload> getAll() {
        return fileUploadRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FileUpload> getById(@PathVariable Long id) {
        return fileUploadRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public FileUpload create(@RequestBody FileUpload file) {
        return fileUploadRepository.save(file);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FileUpload> update(@PathVariable Long id, @RequestBody FileUpload updated) {
        return fileUploadRepository.findById(id).map(file -> {
            file.setFileName(updated.getFileName());
            file.setFileUrl(updated.getFileUrl());
            file.setProject(updated.getProject());
            return ResponseEntity.ok(fileUploadRepository.save(file));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        fileUploadRepository.deleteById(id);
    }
}

