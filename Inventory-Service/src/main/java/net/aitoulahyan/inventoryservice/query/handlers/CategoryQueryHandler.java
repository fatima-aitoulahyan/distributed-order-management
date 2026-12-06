package net.aitoulahyan.inventoryservice.query.handlers;

import net.aitoulahyan.inventoryservice.query.dtos.CategoryResponseDTO;
import net.aitoulahyan.inventoryservice.query.entities.Category;
import net.aitoulahyan.inventoryservice.query.queries.GetAllCategoryQuery;
import net.aitoulahyan.inventoryservice.query.queries.GetCategoryQuery;
import net.aitoulahyan.inventoryservice.query.repository.CategoryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryQueryHandler {
    @Autowired
    private CategoryRepository categoryRepository;

    @QueryHandler
    public List<CategoryResponseDTO> on(GetAllCategoryQuery query) {

        return categoryRepository.findAll()
                .stream()
                .map(category -> new CategoryResponseDTO(
                        category.getId(),
                        category.getName(),
                        category.getDescription()
                ))
                .toList();
    }

    @QueryHandler
    public CategoryResponseDTO on(GetCategoryQuery query){
        Category category = categoryRepository.findById(query.getCategoryId()).orElseThrow();
        return new CategoryResponseDTO(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }
}
