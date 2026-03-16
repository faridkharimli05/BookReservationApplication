package com.example.bookreservationapplication.service;

import com.example.bookreservationapplication.entity.Book;
import com.example.bookreservationapplication.entity.Reservation;
import com.example.bookreservationapplication.entity.User;
import com.example.bookreservationapplication.repository.BookRepository;
import com.example.bookreservationapplication.repository.ReservationRepository;
import com.example.bookreservationapplication.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final ReservationRepository reservationRepository;

    @Override
    public String createReservation(Long userId, Long bookId) {

        User user = userRepository.findById(userId).orElseThrow();

        if (!user.getActive()) {
            throw new RuntimeException("User inactive");
        }

        Book book = bookRepository.findById(bookId).orElseThrow();

        if (book.getStockCount() <= 0) {
            throw new RuntimeException("Book not available");
        }

        long count = reservationRepository.countByUserIdAndApprovedTrue(userId);

        if (count >= 3) {
            throw new RuntimeException("Maximum book limit reached");
        }

        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setBook(book);
        reservation.setCreatedAt(LocalDateTime.now());
        reservation.setApproved(false);

        reservationRepository.save(reservation);

        return "Reservation request created";
    }

    @Override
    public String approveReservation(Long reservationId) {

        Reservation reservation = reservationRepository.findById(reservationId).orElseThrow();

        reservation.setApproved(true);

        Book book = reservation.getBook();
        book.setStockCount(book.getStockCount() - 1);

        reservationRepository.save(reservation);
        bookRepository.save(book);

        return "Reservation approved";
    }
}