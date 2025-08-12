package com.phoenix.taxi_booking.controller;

import com.phoenix.taxi_booking.dto.Response.BookingResponse;
import com.phoenix.taxi_booking.dto.request.BookingRequest;
import com.phoenix.taxi_booking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {
    @Autowired
    BookingService bookingService;
    @PostMapping("/bookCab/{customerId}")
    public BookingResponse bookCab(@RequestBody BookingRequest bookingRequest, @PathVariable("customerId") int customerId){
        BookingResponse bookingResponse=bookingService.bookCab(bookingRequest,customerId);
        return bookingResponse;
    }

}
