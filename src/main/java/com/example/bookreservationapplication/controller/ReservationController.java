package com.example.bookreservationapplication.controller;

import com.example.bookreservationapplication.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping("/create")
    public String create(@RequestParam Long userId, @RequestParam Long bookId) {
        return reservationService.createReservation(userId, bookId);
    }

    @PostMapping("/approve")
    public String approve(@RequestParam Long reservationId) {
        return reservationService.approveReservation(reservationId);
    }
}