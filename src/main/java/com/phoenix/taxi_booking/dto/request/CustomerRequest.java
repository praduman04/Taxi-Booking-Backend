package com.phoenix.taxi_booking.dto.request;

import com.phoenix.taxi_booking.enums.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CustomerRequest {
    private String name;
    private String username;
    private String password;
    //private String role;
    private int age;
    private  String emailId;

    private Gender gender;
}
