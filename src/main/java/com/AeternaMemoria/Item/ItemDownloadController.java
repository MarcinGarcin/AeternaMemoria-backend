package com.AeternaMemoria.Item;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api")
public class ItemDownloadController {
    

    private Path fileStorageLocation = Paths.get("C:\\Users\\Marcin\\VSCodeProjects\\AeternaMemoria-backend\\src\\main\\resources\\Files"); //TODO change to relative path

    



    @GetMapping("/download/{fileName:.+}")
    public ResponseEntity<StreamingResponseBody> downloadLargeFile(@PathVariable String fileName) {
        fileName = fileName.replace('*', '/'); 
        System.out.println(fileName);
        try {
            Path filePath = this.fileStorageLocation.resolve(fileName).normalize();
            File file = filePath.toFile();



            if (!file.exists() || !file.isFile()) {
        
                return ResponseEntity.notFound().build();
            }

            
            String contentType = Files.probeContentType(filePath);
            if (contentType == null) {
                contentType = "application/octet-stream"; 
            }

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"");
            headers.add(HttpHeaders.CONTENT_TYPE, contentType);
            headers.add(HttpHeaders.CONTENT_LENGTH, String.valueOf(file.length())); 

            StreamingResponseBody responseBody = outputStream -> {
                try (InputStream inputStream = new FileInputStream(file)) {
                    byte[] buffer = new byte[4096]; 
                    int bytesRead;
                    while ((bytesRead = inputStream.read(buffer)) != -1) {
                        outputStream.write(buffer, 0, bytesRead);
                    }
                    outputStream.flush(); 
                } catch (IOException e) {
                    
                    System.err.println("Error streaming file: " + e.getMessage());
                    
                }
            };

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(responseBody);

        } catch (IOException ex) {
            System.err.println("Error preparing file for download: " + ex.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
}