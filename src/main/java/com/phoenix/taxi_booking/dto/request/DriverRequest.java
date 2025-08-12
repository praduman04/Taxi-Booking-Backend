package com.phoenix.taxi_booking.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class DriverRequest {
    private String username;
    private String password;
    //private String role;
    private  String name;
    private int age;
    private  String emailId;
}
