package com.cloudkitchen.engine.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Document(collection = "ingredients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ingredient {
    @Id
    private String id;
    private String name;
    private String brandId;
    private double quantity;      // current stock
    private double maxCapacity;   // max storage
    private double lowStockThreshold; // alert + pricing use
    private String unit; // kg, liter, piece
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;
}