package com.cloudkitchen.engine.model;
import com.cloudkitchen.engine.model.enums.ReservationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Data
@Document(collection = "reservations")
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    private String id;
    private String userId;
    private String menuItemId;

    private int quantity;
    private ReservationStatus status;
    private Instant createdAt;
    private Instant expiresAt;

    public Reservation(String userId, String menuItemId, int quantity) {
    }
}