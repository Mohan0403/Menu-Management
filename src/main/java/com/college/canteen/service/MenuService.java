package com.college.canteen.service;

import com.college.canteen.dto.MenuItemInput;
import com.college.canteen.entity.MenuItem;
import com.college.canteen.repository.MenuRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {

    private final MenuRepo menuRepo;

    public MenuService(MenuRepo menuRepo) {
        this.menuRepo = menuRepo;
    }

    public MenuItem saveItem(MenuItemInput input) {
        MenuItem menuItem = new MenuItem();
        menuItem.setItemName(input.getItemName());
        menuItem.setItemPrice(input.getItemPrice());
        menuItem.setItemCategory(input.getItemCategory());
        menuItem.setAvailableToday(input.isAvailableToday());
        return menuRepo.save(menuItem);
    }

    public List<MenuItem> getMenuList() {
        return menuRepo.findAll();
    }

    public MenuItem editItem(Long id, MenuItemInput input) {
        MenuItem menuItem = menuRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        menuItem.setItemName(input.getItemName());
        menuItem.setItemPrice(input.getItemPrice());
        menuItem.setItemCategory(input.getItemCategory());
        menuItem.setAvailableToday(input.isAvailableToday());
        return menuRepo.save(menuItem);
    }

    public void deleteItem(Long id) {
        MenuItem menuItem = menuRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        menuRepo.delete(menuItem);
    }
}
