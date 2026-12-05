package net.aitoulahyan.inventoryservice.evens;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class CategoryCretedEvent {
    private String category_id;
    private String name;
    private String description;
}
