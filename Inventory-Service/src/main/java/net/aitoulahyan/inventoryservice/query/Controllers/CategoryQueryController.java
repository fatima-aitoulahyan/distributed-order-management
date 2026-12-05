package net.aitoulahyan.inventoryservice.query.Controllers;

import net.aitoulahyan.inventoryservice.query.dtos.CategoryResponseDTO;
import net.aitoulahyan.inventoryservice.query.entities.Category;
import net.aitoulahyan.inventoryservice.query.queries.GetAllCategoryQuery;
import net.aitoulahyan.inventoryservice.query.queries.GetCategoryQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/category")
public class CategoryQueryController {
    @Autowired
    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<CategoryResponseDTO>> getAllCategory(){
        CompletableFuture<List<CategoryResponseDTO>> response = queryGateway.query(
                new GetAllCategoryQuery(),
                ResponseTypes.multipleInstancesOf(CategoryResponseDTO.class));
        return response;

    }
    @GetMapping("/category/{categoryId}")
    public CompletableFuture<CategoryResponseDTO> getCategory(
            @PathVariable String categoryId) {

        return queryGateway.query(
                new GetCategoryQuery(categoryId),
                ResponseTypes.instanceOf(CategoryResponseDTO.class)
        );
    }
}
