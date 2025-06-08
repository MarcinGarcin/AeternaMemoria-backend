package com.AeternaMemoria.Item;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class ItemCrawler {

    private Path basePath;


    public ItemCrawler(@Value("${file.storage.base-path}") String basePath) {
        this.basePath = Paths.get(basePath).toAbsolutePath();
    }

    public List<File> listAllFiles(String endpoint) throws IOException {
        Path fullPath = this.basePath.resolve(endpoint).normalize();

        if (!fullPath.startsWith(this.basePath)) {
            throw new IOException("Access denied: path is outside of the allowed directory.");
        }

        if (!Files.exists(fullPath) || !Files.isDirectory(fullPath)) {
             return List.of(); 
        }

        try (Stream<Path> paths = Files.walk(fullPath,1)) {
            return paths
                    .filter(path -> !path.equals(fullPath)) 
                    .map(Path::toFile)
                    .collect(Collectors.toList());
        }
    }
}