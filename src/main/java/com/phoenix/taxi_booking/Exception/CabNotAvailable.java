package com.phoenix.taxi_booking.Exception;

public class CabNotAvailable extends RuntimeException {
    public CabNotAvailable(String message) {
        super(message);
    }
}
