package com.AeternaMemoria.Item;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ItemController {

    private final ItemService itemService;

    @Autowired
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/items/{*endpoint}")
    public List<Item> getItems(@PathVariable String endpoint) throws IOException {
        String sanitizedEndpoint = endpoint.replace('*', '/');
        return itemService.getItemsFromEndpoint(sanitizedEndpoint);
    }

    @GetMapping("/items")
    public List<Item> getRootItems() throws IOException {
        return itemService.getItemsFromEndpoint("");
    }

    @DeleteMapping("/items/{*path}")
    public ResponseEntity<Void> deleteItem(@PathVariable String path) {
        try {
            itemService.deleteItem(path);
            return ResponseEntity.noContent().build();
        } catch (IOException e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/items/upload")
    public ResponseEntity<Void> uploadFiles(@RequestParam("files") MultipartFile[] files, @RequestParam("path") String path) {
        try {
            itemService.uploadFiles(files, path);
            return ResponseEntity.ok().build();
        } catch (IOException e) {
            return ResponseEntity.status(500).build();
        }
    }
}