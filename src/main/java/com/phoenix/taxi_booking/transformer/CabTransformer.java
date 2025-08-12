package com.phoenix.taxi_booking.transformer;

import com.phoenix.taxi_booking.dto.Response.CabResponse;
import com.phoenix.taxi_booking.dto.request.CabRequest;
import com.phoenix.taxi_booking.models.Cab;
import com.phoenix.taxi_booking.models.Driver;

public class CabTransformer {
    public static Cab cabRequestToCab(CabRequest cabRequest){
        return Cab.builder()
                .cabModel(cabRequest.getCabModel())
                .cabNumber(cabRequest.getCabNumber())
                .perKmRate(cabRequest.getPerKmRate())
                .available(true)
                .build();
    }
    public  static CabResponse cabToCabResponse(Cab cab, Driver driver){
        return CabResponse.builder()
                .cabId(cab.getCabId())
                .cabModel(cab.getCabModel())
                .cabNumber(cab.getCabNumber())
                .perKmRate(cab.getPerKmRate())
                .available(cab.isAvailable())
                .driver(DriverTransformer.driverToDriverResponse(driver))
                .build();

    }
    public static void updateCabData( Cab cab, CabRequest request){
         if(request.getPerKmRate()!=0){
             cab.setPerKmRate(request.getPerKmRate());
         }
    }
}
