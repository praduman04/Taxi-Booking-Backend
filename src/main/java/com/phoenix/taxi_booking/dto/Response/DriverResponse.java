package com.phoenix.taxi_booking.dto.Response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class DriverResponse {
    private int driverId;
    private String username;
    private String password;
    private  String name;
    private String role;
    private int age;
    private String emailId;
}
