package com.example.bookreservationapplication.service;

public interface ReservationService {

    String createReservation(Long userId, Long bookId);

    String approveReservation(Long reservationId);
}