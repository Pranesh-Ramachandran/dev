package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entitty.FileUpload;

public interface FileUploadRepository extends JpaRepository<FileUpload, Long> {
}
