package com.example.tripeasy1.repository;

import com.example.tripeasy1.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {
}
