package com.phoenix.taxi_booking.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CabRequest {
   private String cabNumber;
  private  String cabModel;
   private double perKmRate;
}
