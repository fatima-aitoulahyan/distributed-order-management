package net.aitoulahyan.customerservice.commande.dtos;

import lombok.Data;

@Data
public class AddCustomerRequestDTO {
    private String name;
    private String email;
    private String adresse;
    private String tele;
}
