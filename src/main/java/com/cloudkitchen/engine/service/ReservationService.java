package com.cloudkitchen.engine.service;

import com.cloudkitchen.engine.exception.ResourceNotFoundException;
import com.cloudkitchen.engine.model.Reservation;
import com.cloudkitchen.engine.model.enums.ReservationStatus;
import com.cloudkitchen.engine.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepo;
    private final InventoryService inventoryService;


    @Transactional
    public Reservation createReservation(String userId, String menuItemId, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }


        inventoryService.checkAndReserve(menuItemId, quantity);


        Reservation r = new Reservation();
        r.setUserId(userId);
        r.setMenuItemId(menuItemId);
        r.setQuantity(quantity);

        r.setStatus(ReservationStatus.RESERVED);

        r.setCreatedAt(Instant.now());
        r.setExpiresAt(Instant.now().plusSeconds(600));

        return reservationRepo.save(r);
    }


    @Transactional
    public void confirm(String reservationId) {

        Reservation r = reservationRepo.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found"));


        if (Instant.now().isAfter(r.getExpiresAt())) {

            r.setStatus(ReservationStatus.EXPIRED);
            reservationRepo.save(r);

            throw new IllegalStateException("Reservation expired");
        }

        r.setStatus(ReservationStatus.CONFIRMED);
        reservationRepo.save(r);
    }
}