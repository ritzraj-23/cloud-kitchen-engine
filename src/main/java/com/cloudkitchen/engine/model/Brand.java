package com.cloudkitchen.engine.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;


@Document(collection = "brands")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Brand {
    @Id
    private String id;
    private String name;
    private String createdBy;
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;

}