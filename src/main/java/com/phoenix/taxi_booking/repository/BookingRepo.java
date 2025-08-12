package com.phoenix.taxi_booking.repository;

import com.phoenix.taxi_booking.models.Booking;
import com.phoenix.taxi_booking.models.Cab;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepo extends JpaRepository<Booking,Integer> {


}
