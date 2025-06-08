package com.AeternaMemoria.Item;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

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

    @GetMapping("/items/{endpoint}")
    public List<Item> getItems(@PathVariable String endpoint) throws IOException {
        System.out.println(endpoint);
        endpoint = endpoint.replace('.', '/'); 
        System.out.println(endpoint);
        return itemService.getItemsFromEndpoint(endpoint);
    }

    @GetMapping("/items")
    public List<Item> getRootItems() throws IOException {
        return itemService.getItemsFromEndpoint("");
    }
}