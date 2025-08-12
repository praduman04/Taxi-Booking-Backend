package com.phoenix.taxi_booking.transformer;

import com.phoenix.taxi_booking.dto.Response.BookingResponse;
import com.phoenix.taxi_booking.dto.request.BookingRequest;
import com.phoenix.taxi_booking.enums.TripStatus;
import com.phoenix.taxi_booking.models.Booking;
import com.phoenix.taxi_booking.models.Cab;
import com.phoenix.taxi_booking.models.Customer;
import com.phoenix.taxi_booking.models.Driver;

public class BookingTransformer {
    public static Booking bookingRequestToBooking(BookingRequest bookingRequest, double perKmRate){
        return Booking.builder()
                .pickup(bookingRequest.getPickup())
                .destination(bookingRequest.getDestination())
                .tripDistanceInKm(bookingRequest.getTripDistanceInKm())
                .tripStatus(TripStatus.PENDING)
                .billAmount(bookingRequest.getTripDistanceInKm()*perKmRate)
                .build();
    }
    public static BookingResponse bookingToBookingResponse(Booking booking, Cab cab, Customer customer, Driver driver){
        return BookingResponse.builder()
                .bookingId(booking.getBookingId())
                .pickup(booking.getPickup())
                .destination(booking.getDestination())
                .tripDistanceInKm(booking.getTripDistanceInKm())
                .tripStatus(booking.getTripStatus())
                .billAmount(booking.getBillAmount())
                .bookedAt(booking.getBookedAt())
                .lastUpdateAt(booking.getLastUpdateAt())
                .cabResponse(CabTransformer.cabToCabResponse(cab,driver))
                .customer(CustomerTransformer.customerToCustomerResponse(customer))
                .build();
    }
}
