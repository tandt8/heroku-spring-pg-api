package com.tandt8.api.web;

import com.tandt8.api.model.Item;
import com.tandt8.api.repo.ItemRepository;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final ItemRepository itemRepository;

    public ApiController(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
                "service", "heroku-spring-pg-api",
                "database", "postgresql",
                "status", "UP",
                "timestamp", Instant.now().toString());
    }

    @GetMapping("/items")
    public List<Item> listItems() {
        return itemRepository.findAll();
    }

    @PostMapping("/items")
    public Item createItem(@RequestBody Map<String, String> payload) {
        String name = payload.getOrDefault("name", "Untitled");
        String status = payload.getOrDefault("status", "ACTIVE");
        return itemRepository.save(new Item(name, status));
    }
}
