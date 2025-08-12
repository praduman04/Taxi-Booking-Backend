package com.phoenix.taxi_booking.Exception;

public class CabNotFound extends RuntimeException {
    public CabNotFound(String message) {
        super(message);
    }
}
