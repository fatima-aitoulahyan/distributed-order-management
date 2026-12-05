package net.aitoulahyan.inventoryservice.query.handlers;

import net.aitoulahyan.inventoryservice.evens.CategoryCretedEvent;
import net.aitoulahyan.inventoryservice.query.entities.Category;
import net.aitoulahyan.inventoryservice.query.repository.CategoryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CategoryEventHandler {
    @Autowired
    private CategoryRepository categoryRepository;

    @EventHandler
    public Category on(CategoryCretedEvent event){
        Category category = Category.builder()
                .id(event.getCategory_id())
                .name(event.getName())
                .description(event.getDescription())
                .build();
        categoryRepository.save(category);
        return category;
    }
}
