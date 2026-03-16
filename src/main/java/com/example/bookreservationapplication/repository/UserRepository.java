package com.example.bookreservationapplication.repository;

import com.example.bookreservationapplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}