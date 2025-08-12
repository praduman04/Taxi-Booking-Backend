package com.phoenix.taxi_booking.repository;

import com.phoenix.taxi_booking.models.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DriverRepo extends JpaRepository<Driver,Integer> {

    Optional<Driver> findByCab_CabId( int cabId);
    Optional<Driver>findByUsername(String username);
    Optional<Driver>findByCab_cabNumber(String cabNumber);
}
