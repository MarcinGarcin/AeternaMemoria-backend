package com.AeternaMemoria.Item;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api")
public class ItemController {
    
    private final ItemCrawler itemCrawler;
    
    @Autowired
    public ItemController(ItemCrawler itemCrawler) {
        this.itemCrawler = itemCrawler;
    }
    @GetMapping("/items")
    public List<Item> getItems() throws IOException {
        List<Item> items = new ArrayList<>();
        for(File file : itemCrawler.listAllFiles()) {
            String name = file.getName();
            int size = (int) file.length();
            String user = System.getProperty("user.name");
            Type type = file.isDirectory() ? Type.directory : Type.file;
            String path = file.getPath();
            items.add(new Item(name, size, user, type, path));
        }
        return items;
    }
}