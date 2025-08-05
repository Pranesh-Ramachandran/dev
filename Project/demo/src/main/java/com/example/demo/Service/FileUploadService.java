package com.example.demo.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entitty.FileUpload;
import com.example.demo.Repository.FileUploadRepository;

import java.util.List;

@Service
public class FileUploadService {
    @Autowired
    private FileUploadRepository fileUploadRepository;

    public List<FileUpload> getAllFiles() {
        return fileUploadRepository.findAll();
    }

    public FileUpload getFileById(Long id) {
        return fileUploadRepository.findById(id).orElse(null);
    }

    public FileUpload saveFile(FileUpload fileUpload) {
        return fileUploadRepository.save(fileUpload);
    }

    public void deleteFile(Long id) {
        fileUploadRepository.deleteById(id);
    }
}
