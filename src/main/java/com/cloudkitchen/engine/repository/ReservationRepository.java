package com.cloudkitchen.engine.repository;

import com.cloudkitchen.engine.model.Reservation;
import com.cloudkitchen.engine.model.enums.ReservationStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends MongoRepository<Reservation, String> {

    List<Reservation> findByStatus(ReservationStatus status);

    List<Reservation> findByUserId(String userId);
}