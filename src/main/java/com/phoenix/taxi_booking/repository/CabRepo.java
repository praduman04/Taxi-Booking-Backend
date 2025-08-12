package com.phoenix.taxi_booking.repository;

import com.phoenix.taxi_booking.models.Cab;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CabRepo extends JpaRepository<Cab,Integer> {
    @Query(value = "SELECT * FROM cab WHERE available = true LIMIT 1", nativeQuery = true)
    Cab getCabRandomly();
    Optional<Cab>findByCabId(int id);
    Optional<Cab>findByCabNumber(String cabNumber);
    @Query(value = "SELECT * FROM cab WHERE available = true", nativeQuery = true)
    Page<Cab>findAllAvailableCab(Pageable pageable);

}

