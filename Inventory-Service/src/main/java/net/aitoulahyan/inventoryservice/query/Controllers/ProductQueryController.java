package net.aitoulahyan.inventoryservice.query.Controllers;

import net.aitoulahyan.inventoryservice.query.entities.Product;
import net.aitoulahyan.inventoryservice.query.queries.GetAllProductQuery;
import net.aitoulahyan.inventoryservice.query.queries.GetProductQuery;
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
@RequestMapping("/query/product")
public class ProductQueryController {

    @Autowired
    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Product>> getAllProduct() {

        return queryGateway.query(
                new GetAllProductQuery(),
                ResponseTypes.multipleInstancesOf(Product.class)
        );
    }

    @GetMapping("/product/{productId}")
    public CompletableFuture<Product> getProduct(
            @PathVariable String productId) {

        return queryGateway.query(
                new GetProductQuery(productId),
                ResponseTypes.instanceOf(Product.class)
        );
    }
}