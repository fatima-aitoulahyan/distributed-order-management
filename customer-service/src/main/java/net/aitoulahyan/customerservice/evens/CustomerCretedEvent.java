package net.aitoulahyan.customerservice.evens;

import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public class CustomerCretedEvent {
    private String idCustomer;
    private String name;
    private String email;
    private String adresse;
    private String tele;
}
