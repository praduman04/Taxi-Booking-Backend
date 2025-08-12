package com.phoenix.taxi_booking.Exception;

public class CustomerNotFound extends RuntimeException{
    public  CustomerNotFound(String msg){
        super(msg);
    }
}
