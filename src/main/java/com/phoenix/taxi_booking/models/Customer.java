package com.phoenix.taxi_booking.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.phoenix.taxi_booking.enums.Gender;
import jakarta.persistence.*;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customerId;
    private String username;
    private String password;
    private String role;
    private String name;
    private int age;
    @Column(unique = true,nullable = false)
    private  String emailId;
    @Enumerated(value = EnumType.STRING)
    private Gender gender;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="customer_id")
    @JsonManagedReference
    private List<Booking> bookings;
}
