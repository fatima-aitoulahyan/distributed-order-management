package net.aitoulahyan.inventoryservice.query.handlers;

import net.aitoulahyan.inventoryservice.evens.ProductCretedEvent;
import net.aitoulahyan.inventoryservice.query.entities.Category;
import net.aitoulahyan.inventoryservice.query.entities.Product;
import net.aitoulahyan.inventoryservice.query.repository.CategoryRepository;
import net.aitoulahyan.inventoryservice.query.repository.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductEventHandler {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    @EventHandler
    public void on(ProductCretedEvent event){

        Category category = categoryRepository.findById(event.getCategoryId())
                .orElseThrow(() -> new IllegalStateException(
                        "Category not found in read model with id: " + event.getCategoryId()
                ));
        Product product= Product.builder()
                .id(event.getId())
                .name(event.getName())
                .price(event.getPrice())
                .category(category)
                .status(event.getStatus())
                .quantity(event.getQuantity())
                .build();
        productRepository.save(product);
    }
}
