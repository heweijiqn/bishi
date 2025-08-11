package com.example.demo.controller;

import com.example.demo.model.Item;
import com.example.demo.service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping
public class ItemController {

   @Autowired
   private Service service;

    public ItemController(Service service) {
        this.service = service;
    }

    @GetMapping("/items")
    public ResponseEntity<?> getItems(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit) {

        if (page < 1) page = 1;
        if (limit < 1 || limit > 100) limit = 10;

        List<Item> itemsPage = service.getItemsPage(page, limit);
        int total = service.getItemsTotal();

        Map<String, Object> response = new HashMap<>();
        response.put("page", page);
        response.put("limit", limit);
        response.put("total", total);
        response.put("items", itemsPage);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Item>> searchItems(@RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(service.searchItems(keyword));
    }
}
