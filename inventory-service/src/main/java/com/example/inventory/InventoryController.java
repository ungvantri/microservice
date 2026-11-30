package com.example.inventory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public Map<String, Integer> all() {
        return inventoryService.getAllStock();
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Integer> one(@PathVariable String productId) {
        Integer qty = inventoryService.getStock(productId);
        return qty == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(qty);
    }
}
