package com.cloudkitchen.engine.model;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.cloudkitchen.engine.model.enums.Role;
import java.time.Instant;


@Document(collection = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String id;
    @Indexed(unique = true)
    private String email;
    @JsonIgnore
    private String passwordHash;
    private String fullName;
    private Role role;
    private String brandId;
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;
}