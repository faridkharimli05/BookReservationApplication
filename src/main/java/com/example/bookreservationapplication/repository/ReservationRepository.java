package com.example.bookreservationapplication.repository;

import com.example.bookreservationapplication.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    long countByUserIdAndApprovedTrue(Long userId);

    List<Reservation> findByApprovedFalseAndCreatedAtBefore(LocalDateTime time);
}