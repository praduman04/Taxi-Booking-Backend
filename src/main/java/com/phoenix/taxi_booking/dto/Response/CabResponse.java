package com.phoenix.taxi_booking.dto.Response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CabResponse {
    int cabId;
    String cabNumber;
    String cabModel;
    double perKmRate;
    boolean available;
    DriverResponse driver;
}
