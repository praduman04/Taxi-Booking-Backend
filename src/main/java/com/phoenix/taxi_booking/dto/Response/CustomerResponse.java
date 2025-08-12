package com.phoenix.taxi_booking.dto.Response;

import com.phoenix.taxi_booking.enums.Gender;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CustomerResponse {
    private String username;
    private String password;
    private String name;
    private int age;
    private  String emailId;
    private String role;

    private Gender gender;
}
