package com.example.bookreservationapplication.scheduler;

import com.example.bookreservationapplication.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class ReservationScheduler {

    private final ReservationRepository reservationRepository;

    @Scheduled(fixedRate = 60000)
    public void deleteExpiredReservations() {

        reservationRepository.deleteAll(
                reservationRepository.findByApprovedFalseAndCreatedAtBefore(
                        LocalDateTime.now().minusHours(2)
                )
        );
    }
}