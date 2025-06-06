package com.AeternaMemoria.Item;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api")
public class ItemController {
    
    @GetMapping("/items")
    public List<Item> getItems() {
        System.out.println("request");
        List<Item> items = new ArrayList<>();
        items.add(new Item("file1.txt", 100, "Jarek", Type.file));
        items.add(new Item("dir1", 0, "Marek", Type.directory));
        items.add(new Item("file1.txt", 100, "Jarek", Type.file));
        items.add(new Item("dir1", 0, "Marek", Type.directory));
        items.add(new Item("file1.txt", 100, "Jarek", Type.file));
        items.add(new Item("dir1", 0, "Marek", Type.directory));
        items.add(new Item("file1.txt", 100, "Jarek", Type.file));
        items.add(new Item("dir1", 0, "Marek", Type.directory));
        items.add(new Item("file1.txt", 100, "Jarek", Type.file));
        items.add(new Item("dir1", 0, "Marek", Type.directory));
        items.add(new Item("file1.txt", 100, "Jarek", Type.file));
        items.add(new Item("dir1", 0, "Marek", Type.directory));
        items.add(new Item("file1.txt", 100, "Jarek", Type.file));
        items.add(new Item("dir1", 0, "Marek", Type.directory));
        items.add(new Item("file1.txt", 100, "Jarek", Type.file));
        items.add(new Item("dir1", 0, "Marek", Type.directory));
    
        return items;
    }
}