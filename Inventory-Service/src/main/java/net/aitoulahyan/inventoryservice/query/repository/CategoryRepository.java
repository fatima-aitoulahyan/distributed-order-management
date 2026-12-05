package net.aitoulahyan.inventoryservice.query.repository;

import net.aitoulahyan.inventoryservice.query.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,String> {
}
