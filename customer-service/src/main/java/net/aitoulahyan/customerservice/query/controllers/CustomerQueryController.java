package net.aitoulahyan.customerservice.query.controllers;

import net.aitoulahyan.customerservice.query.dtos.CustomerResponseDTO;
import net.aitoulahyan.customerservice.query.entities.Customer;
import net.aitoulahyan.customerservice.query.queries.GetAllCustomersQuery;
import net.aitoulahyan.customerservice.query.queries.GetCustomerQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/customers")
public class CustomerQueryController {
    @Autowired
    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Customer>> getAllAccount(){
        CompletableFuture<List<Customer>> response = queryGateway.query(
                new GetAllCustomersQuery(),
                ResponseTypes.multipleInstancesOf(Customer.class));
        return response;

    }
    @GetMapping("/customer/{customerId}")
    public CompletableFuture<CustomerResponseDTO> getAccount(
            @PathVariable String customerId) {

        return queryGateway.query(
                new GetCustomerQuery(customerId),
                ResponseTypes.instanceOf(CustomerResponseDTO.class)
        );
    }
}
