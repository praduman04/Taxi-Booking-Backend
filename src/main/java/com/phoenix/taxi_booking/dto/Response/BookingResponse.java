package com.phoenix.taxi_booking.dto.Response;

import com.phoenix.taxi_booking.enums.TripStatus;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookingResponse {
    private int bookingId;
    private  String pickup;
    private  String destination;
    private double tripDistanceInKm;
    private TripStatus tripStatus;
    private double billAmount;
    private Date bookedAt;
    private Date lastUpdateAt;
    private CabResponse cabResponse;
    private CustomerResponse customer;
}
