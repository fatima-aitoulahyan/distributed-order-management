package net.aitoulahyan.orderservice.query.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Entity
@NoArgsConstructor @AllArgsConstructor @Builder @Getter @Setter
public class OrderLine {
    @Id
    private String id;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;
    @ManyToOne
    @JoinColumn(name = "order_id") @JsonIgnore
    private Order order;
}
