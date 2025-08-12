package com.phoenix.taxi_booking.service;

import com.phoenix.taxi_booking.Exception.DriverNotFound;
import com.phoenix.taxi_booking.dto.Response.DriverResponse;
import com.phoenix.taxi_booking.dto.request.DriverRequest;
import com.phoenix.taxi_booking.models.Booking;
import com.phoenix.taxi_booking.models.Driver;
import com.phoenix.taxi_booking.repository.DriverRepo;
import com.phoenix.taxi_booking.transformer.DriverTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DriverService {
    @Autowired
    DriverRepo driverRepo;
    public DriverResponse addDriver(DriverRequest driverRequest){
        Driver driver= DriverTransformer.driverRequestToDriver(driverRequest);
        Driver newDriver=driverRepo.save(driver);
        DriverResponse newDriverResponse=DriverTransformer.driverToDriverResponse(newDriver);
        return newDriverResponse;
    }
    public DriverResponse findByUsername(String username){
        Optional<Driver>data=driverRepo.findByUsername(username);
        if(data.isEmpty()){
            throw new DriverNotFound("Driver Not Found");
        }
        return DriverTransformer.driverToDriverResponse(data.get());
    }
    public DriverResponse findByCabId(int cabId){
        Optional<Driver>data=driverRepo.findByCab_CabId(cabId);
        if(data.isEmpty()){
            throw new DriverNotFound("Driver Not Found");
        }
        return DriverTransformer.driverToDriverResponse(data.get());
    }
    public DriverResponse findByCabNumber(String cabNumber){
        Optional<Driver>data=driverRepo.findByCab_cabNumber(cabNumber);
        if(data.isEmpty()){
            throw new DriverNotFound("Driver Not Found");
        }
        return DriverTransformer.driverToDriverResponse(data.get());
    }
    public List<Booking> listAllBookings(String username){
        Optional<Driver>data=driverRepo.findByUsername(username);
        if(data.isEmpty()){
            throw new DriverNotFound("Driver Not Found");
        }
        return data.get().getBookings();

    }
    @Transactional
    public DriverResponse delete(String username){
        Optional<Driver>data=driverRepo.findByUsername(username);
        if(data.isEmpty()){
            throw new DriverNotFound("Driver Not Found");
        }
        Driver driver=data.get();
        driverRepo.delete(driver);
        return DriverTransformer.driverToDriverResponse(driver);
    }
    @Transactional
    public DriverResponse updateDriver(String username,DriverRequest driverRequest){
        Optional<Driver>data=driverRepo.findByUsername(username);
        if(data.isEmpty()){
            throw new DriverNotFound("Driver Not Found");
        }
        Driver driver=data.get();
        DriverTransformer.updateDriver(driver,driverRequest);
        Driver updateDriver=driverRepo.save(driver);
        return DriverTransformer.driverToDriverResponse(updateDriver);
    }

}
