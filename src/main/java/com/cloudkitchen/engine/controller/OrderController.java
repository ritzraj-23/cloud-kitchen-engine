package com.cloudkitchen.engine.controller;

import com.cloudkitchen.engine.model.Reservation;
import com.cloudkitchen.engine.service.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final ReservationService reservationService;
    public OrderController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public ResponseEntity<Reservation> reserve(
            @RequestParam String menuItemId,
            @RequestParam int quantity) {
        String userId = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                reservationService.createReservation(userId, menuItemId, quantity)
        );
    }
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/{id}/confirm")
    public ResponseEntity<String> confirm(@PathVariable String id) {
        reservationService.confirm(id);
        return ResponseEntity.ok("Order confirmed");
    }
}