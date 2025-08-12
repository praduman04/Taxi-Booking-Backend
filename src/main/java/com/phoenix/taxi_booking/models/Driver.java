package com.phoenix.taxi_booking.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int driverId;
    @Column(nullable = false)
    private String name;
    private String username;
    private String password;
    private String role;
    private int age;
    @Column(unique = true,nullable = false)
    private  String emailId;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="driver_id")
    @JsonManagedReference
    private List<Booking> bookings;
    @OneToOne(cascade=CascadeType.ALL )
    @JoinColumn(name="cab_id")
    private Cab cab;
}
