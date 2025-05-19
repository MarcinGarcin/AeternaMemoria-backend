package com.AeternaMemoria.Item;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.AeternaMemoria.User.User;

@RestController
@RequestMapping("/")
public class ItemController {
    
    @GetMapping()
    public List<Item> getItems() {
        List<Item> items = new ArrayList<>();
        items.add(new Item("file1.txt", 100, new User(), Type.file));
        items.add(new Item("file2.txt", 200, new User(), Type.file));
        items.add(new Item("dir1", 0, new User(), Type.directory));
        items.add(new Item("dir2", 0, new User(), Type.directory));
        items.add(new Item("file3.txt", 300, new User(), Type.file));
        items.add(new Item("file4.txt", 400, new User(), Type.file));
        items.add(new Item("dir3", 0, new User(), Type.directory));
        items.add(new Item("dir4", 0, new User(), Type.directory));
        items.add(new Item("file5.txt", 500, new User(), Type.file));
        items.add(new Item("file6.txt", 600, new User(), Type.file));
        items.add(new Item("dir5", 0, new User(), Type.directory));
        items.add(new Item("dir6", 0, new User(), Type.directory));
        items.add(new Item("file7.txt", 700, new User(), Type.file));
        items.add(new Item("file8.txt", 800, new User(), Type.file));
        items.add(new Item("dir7", 0, new User(), Type.directory));
        return items;
    }
}
