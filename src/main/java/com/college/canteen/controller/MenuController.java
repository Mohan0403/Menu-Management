package com.college.canteen.controller;

import com.college.canteen.dto.MenuItemInput;
import com.college.canteen.entity.MenuItem;
import com.college.canteen.service.MenuService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @PostMapping
    public MenuItem addItem(@Valid @RequestBody MenuItemInput input) {
        return menuService.saveItem(input);
    }

    @GetMapping
    public List<MenuItem> getItems() {
        return menuService.getMenuList();
    }

    @PutMapping("/{id}")
    public MenuItem updateItem(@PathVariable Long id, @Valid @RequestBody MenuItemInput input) {
        return menuService.editItem(id, input);
    }

    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        menuService.deleteItem(id);
        return "Item removed";
    }
}
