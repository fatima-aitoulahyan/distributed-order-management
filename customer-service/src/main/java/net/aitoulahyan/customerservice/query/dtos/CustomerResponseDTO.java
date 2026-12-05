package net.aitoulahyan.customerservice.query.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class CustomerResponseDTO {
    private String name;
    private String email;
    private String adresse;
    private String tele;
}
