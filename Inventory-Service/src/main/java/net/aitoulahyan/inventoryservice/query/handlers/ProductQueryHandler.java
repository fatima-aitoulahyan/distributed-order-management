package net.aitoulahyan.inventoryservice.query.handlers;

import net.aitoulahyan.inventoryservice.query.dtos.CategoryResponseDTO;
import net.aitoulahyan.inventoryservice.query.entities.Category;
import net.aitoulahyan.inventoryservice.query.entities.Product;
import net.aitoulahyan.inventoryservice.query.queries.GetAllCategoryQuery;
import net.aitoulahyan.inventoryservice.query.queries.GetAllProductQuery;
import net.aitoulahyan.inventoryservice.query.queries.GetCategoryQuery;
import net.aitoulahyan.inventoryservice.query.queries.GetProductQuery;
import net.aitoulahyan.inventoryservice.query.repository.ProductRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class ProductQueryHandler {
    @Autowired
    private ProductRepository productRepository;
    @QueryHandler
    public List<Product> on(GetAllProductQuery query){
        return productRepository.findAll();
    }

    @QueryHandler
    public Product on(GetProductQuery query){
        Product product = productRepository.findById(query.getProductId()).orElseThrow();
        return product;
    }
}
