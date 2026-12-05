package net.aitoulahyan.inventoryservice.query.repository;

import net.aitoulahyan.inventoryservice.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
