package net.aitoulahyan.customerservice.query.handlers;
import net.aitoulahyan.customerservice.evens.CustomerCretedEvent;
import net.aitoulahyan.customerservice.query.entities.Customer;
import net.aitoulahyan.customerservice.query.repository.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CustomerEventHandler {
    @Autowired
    private CustomerRepository customerRepository;

    @EventHandler
    public Customer on(CustomerCretedEvent event){
        Customer customer = Customer.builder()
                .id(event.getIdCustomer())
                .name(event.getName())
                .email(event.getEmail())
                .adresse(event.getAdresse())
                .tele(event.getTele())
                .build();
        customerRepository.save(customer);
        return customer;
    }
}
