package com.phoenix.taxi_booking.transformer;

import java.util.ArrayList;

import com.phoenix.taxi_booking.dto.Response.DriverResponse;
import com.phoenix.taxi_booking.dto.request.DriverRequest;
import com.phoenix.taxi_booking.models.Driver;

public class DriverTransformer {
    public static Driver driverRequestToDriver(DriverRequest driverRequest){
        return Driver.builder()
                .username(driverRequest.getUsername())
                .password(driverRequest.getPassword())
                .name(driverRequest.getName())
                .age(driverRequest.getAge())
                .emailId(driverRequest.getEmailId())
                .bookings(new ArrayList<>())
                .role("driver")
                .build();

    }
    public static DriverResponse driverToDriverResponse(Driver driver){
        return DriverResponse.builder()
                .driverId(driver.getDriverId())
                .username(driver.getUsername())
                .password(driver.getPassword())
                .name(driver.getName())
                .age(driver.getAge())
                .emailId(driver.getEmailId())
                .role(driver.getRole())
                .build();
    }
    public static void updateDriver(Driver driver,DriverRequest request){
        if(request.getUsername()!=null){
            driver.setUsername(request.getUsername());
        }
        if (request.getPassword()!=null){
            driver.setPassword(request.getPassword());
        }
        if(request.getName()!=null){
            driver.setName(request.getName());
        }
        if(request.getAge()!=0){
            driver.setAge(request.getAge());
        }
        if(request.getEmailId()!=null){
            driver.setEmailId(request.getEmailId());
        }
    }
}
