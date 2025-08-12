package com.phoenix.taxi_booking.service;

import com.phoenix.taxi_booking.Exception.CabNotFound;
import com.phoenix.taxi_booking.Exception.DriverNotFound;
import com.phoenix.taxi_booking.dto.Response.CabResponse;
import com.phoenix.taxi_booking.dto.request.CabRequest;
import com.phoenix.taxi_booking.models.Cab;
import com.phoenix.taxi_booking.models.Driver;
import com.phoenix.taxi_booking.repository.CabRepo;
import com.phoenix.taxi_booking.repository.DriverRepo;
import com.phoenix.taxi_booking.transformer.CabTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CabService {
    @Autowired
    DriverRepo driverRepo;
    @Autowired
    CabRepo cabRepo;
    public CabResponse addCab(CabRequest cabRequest,int driverId){
        Optional<Driver> driver=driverRepo.findById(driverId);
        if(driver.isEmpty()){
            throw new DriverNotFound("Invalid driver Id");
        }
        Cab newCab= CabTransformer.cabRequestToCab(cabRequest);
        Driver cabDriver=driver.get();
        cabDriver.setCab(newCab);
        Driver savedDriver=driverRepo.save(cabDriver);
        return CabTransformer.cabToCabResponse(savedDriver.getCab(),savedDriver);


    }
    public CabResponse getByCabId(int id){
        Optional<Cab>data=cabRepo.findByCabId(id);
        if(data.isEmpty()){
            throw new CabNotFound("Cab Not Found");
        }
        Optional<Driver>driver=driverRepo.findByCab_CabId(id);
        if(driver.isEmpty()){
            throw new DriverNotFound("Invalid driver Id");
        }
        return CabTransformer.cabToCabResponse(data.get(),driver.get());
    }
    public CabResponse getByCabNumber(String cabNumber){
        Optional<Cab>data=cabRepo.findByCabNumber(cabNumber);
        if(data.isEmpty()){
            throw new CabNotFound("Cab Not Found");
        }
        Optional<Driver>driver=driverRepo.findByCab_cabNumber(cabNumber);
        if(driver.isEmpty()){
            throw new DriverNotFound("Invalid driver Id");
        }
        return CabTransformer.cabToCabResponse(data.get(),driver.get());
    }
//    public Page<CabResponse>listAllAvailableCab(int page,int size){
//        Pageable pageable= PageRequest.of(page,size);
//        Page<Cab> list=cabRepo.findAllAvailableCab(pageable);
//        return list.map(CabTransformer::cabToCabResponse);
//    }
    @Transactional
    public CabResponse deleteCab(int id){
        Optional<Cab>data=cabRepo.findByCabId(id);
        if(data.isEmpty()){
            throw new CabNotFound("Cab Not Found");
        }
        Optional<Driver>driver=driverRepo.findByCab_CabId(id);
        if(driver.isEmpty()){
            throw new DriverNotFound("Invalid driver Id");
        }
        cabRepo.delete(data.get());
        return CabTransformer.cabToCabResponse(data.get(),driver.get());
    }
    @Transactional
    public CabResponse updateCab(int id,CabRequest cabRequest){
        Optional<Cab>data=cabRepo.findByCabId(id);
        if(data.isEmpty()){
            throw new CabNotFound("Cab Not Found");
        }
        Cab cab=data.get();
        CabTransformer.updateCabData(cab,cabRequest);
        Optional<Driver>driver=driverRepo.findByCab_CabId(id);
        if(driver.isEmpty()){
            throw new DriverNotFound("Invalid driver Id");
        }
        cabRepo.save(cab);
        return CabTransformer.cabToCabResponse(cab,driver.get());
    }
}
