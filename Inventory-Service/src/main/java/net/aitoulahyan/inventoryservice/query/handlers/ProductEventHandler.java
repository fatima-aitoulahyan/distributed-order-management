package net.aitoulahyan.inventoryservice.query.handlers;

import net.aitoulahyan.inventoryservice.evens.ProductCretedEvent;
import net.aitoulahyan.inventoryservice.query.entities.Product;
import net.aitoulahyan.inventoryservice.query.repository.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductEventHandler {
    @Autowired
    private ProductRepository productRepository;

    @EventHandler
    public Product on(ProductCretedEvent event){
        Product product= Product.builder()
                .id(event.getId())
                .name(event.getName())
                .price(event.getPrice())
                .category(event.getCategory())
                .status(event.getStatus())
                .quantity(event.getQuantity())
                .build();
        productRepository.save(product);
        return product;
    }
}
