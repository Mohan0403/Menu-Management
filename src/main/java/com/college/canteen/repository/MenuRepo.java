package com.college.canteen.repository;

import com.college.canteen.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepo extends JpaRepository<MenuItem, Long> {
}
