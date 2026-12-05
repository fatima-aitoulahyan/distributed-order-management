package net.aitoulahyan.customerservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder @Data
public class Customer {
    @Id
    private String id;
    private String name;
    private String email;
    private String adresse;
    private String tele;
}
