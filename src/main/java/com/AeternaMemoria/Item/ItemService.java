package com.AeternaMemoria.Item;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemService {

    private final ItemCrawler itemCrawler;

    @Value("${file.storage.base-path}")
    private String baseDirectoryPath; 

    private Path baseLocationPath; 

    public ItemService(ItemCrawler itemCrawler) {
        this.itemCrawler = itemCrawler;
    }

    
    @PostConstruct
    public void init() {
        this.baseLocationPath = Paths.get(baseDirectoryPath).toAbsolutePath().normalize();
        System.out.println("Base file storage path: " + this.baseLocationPath);
    }

    public List<Item> getItemsFromEndpoint(String endpoint) throws IOException {
        List<File> files = itemCrawler.listAllFiles(endpoint);

        return files.stream()
                .map(this::mapFileToItem)
                .collect(Collectors.toList());
    }

    private Item mapFileToItem(File file) {
        try {
            String name = file.getName();
            int size = (int) file.length();
            String owner = Files.getOwner(file.toPath()).getName();
            Type type = file.isDirectory() ? Type.directory : Type.file;

            
            Path relativePath = baseLocationPath.relativize(file.toPath().toAbsolutePath().normalize());
            String path = relativePath.toString().replace("\\", "."); 
            return new Item(name, size, owner, type, path);
        } catch (IOException e) {
            throw new RuntimeException("Could not read file metadata for: " + file.getName(), e);
        }
    }
}