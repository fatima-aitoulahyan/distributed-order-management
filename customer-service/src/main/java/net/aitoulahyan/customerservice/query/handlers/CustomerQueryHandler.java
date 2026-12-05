package net.aitoulahyan.customerservice.query.handlers;

import net.aitoulahyan.customerservice.query.dtos.CustomerResponseDTO;
import net.aitoulahyan.customerservice.query.entities.Customer;
import net.aitoulahyan.customerservice.query.queries.GetAllCustomersQuery;
import net.aitoulahyan.customerservice.query.queries.GetCustomerQuery;
import net.aitoulahyan.customerservice.query.repository.CustomerRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerQueryHandler {
    private CustomerRepository customerRepository;

    public CustomerQueryHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @QueryHandler
    public List<Customer> on(GetAllCustomersQuery query){
        return customerRepository.findAll();
    }
    @QueryHandler
    public CustomerResponseDTO on(GetCustomerQuery query) {

        Customer customer = customerRepository
                .findById(query.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found")
                );

        return new CustomerResponseDTO(
                customer.getName(),
                customer.getEmail(),
                customer.getAdresse(),
                customer.getAdresse()
        );
    }
}
