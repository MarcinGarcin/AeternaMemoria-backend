package com.AeternaMemoria.Item;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.FileSystemUtils;
import org.springframework.web.multipart.MultipartFile;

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
        try {
            Files.createDirectories(baseLocationPath);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize storage location", e);
        }
    }

    public List<Item> getItemsFromEndpoint(String endpoint) throws IOException {
        List<File> files = itemCrawler.listAllFiles(endpoint);
        return files.stream()
                .map(this::mapFileToItem)
                .collect(Collectors.toList());
    }

    public void deleteItem(String path) throws IOException {
        Path itemPath = baseLocationPath.resolve(path).normalize();

        if (!itemPath.startsWith(baseLocationPath)) {
            throw new IOException("Access denied.");
        }

        if (Files.exists(itemPath)) {
            FileSystemUtils.deleteRecursively(itemPath.toFile());
        } else {
            throw new IOException("File or folder not found.");
        }
    }

    public void uploadFiles(MultipartFile[] files, String path) throws IOException {
        Path uploadPath = baseLocationPath.resolve(path).normalize();

        if (!uploadPath.startsWith(baseLocationPath)) {
            throw new IOException("Access denied.");
        }

        Files.createDirectories(uploadPath);

        for (MultipartFile file : files) {
            if (file.isEmpty()) {
                continue;
            }
            Path destinationFile = uploadPath.resolve(Paths.get(file.getOriginalFilename())).normalize();
            file.transferTo(destinationFile);
        }
    }

    private Item mapFileToItem(File file) {
        try {
            String name = file.getName();
            long size = file.length();
            String owner = Files.getOwner(file.toPath()).getName();
            Type type = file.isDirectory() ? Type.directory : Type.file;
            Path relativePath = baseLocationPath.relativize(file.toPath().toAbsolutePath().normalize());
            String path = relativePath.toString().replace(File.separator, "/");
            return new Item(name, size, owner, type, path);
        } catch (IOException e) {
            throw new RuntimeException("Could not read file metadata for: " + file.getName(), e);
        }
    }
}

