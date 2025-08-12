package com.phoenix.taxi_booking.controller;

import com.phoenix.taxi_booking.dto.Response.DriverResponse;
import com.phoenix.taxi_booking.dto.request.DriverRequest;
import com.phoenix.taxi_booking.models.Booking;
import com.phoenix.taxi_booking.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/driver")
public class DriverController {
    @Autowired
    DriverService driverService;
    @PostMapping("/register")
    public ResponseEntity<DriverResponse> addDriver( @RequestBody  DriverRequest driverRequest){
        DriverResponse driverResponse=driverService.addDriver(driverRequest);
        return new ResponseEntity<>(driverResponse, HttpStatus.CREATED);
    }
    @GetMapping("/get_by_username")
    public ResponseEntity<DriverResponse>getBYUsername(@RequestParam String username){
        DriverResponse driverResponse=driverService.findByUsername(username);
        return new ResponseEntity<>(driverResponse,HttpStatus.OK);
    }
    @GetMapping("/get_by_cab_id")
    public ResponseEntity<DriverResponse>getByCabId(@RequestParam int cabId){
        DriverResponse driverResponse=driverService.findByCabId(cabId);
        return new ResponseEntity<>(driverResponse,HttpStatus.OK);
    }
    @GetMapping("/get_by_cab_number")
    public ResponseEntity<DriverResponse>getByCabNumber(@RequestParam String cabNumber){
        DriverResponse driverResponse=driverService.findByCabNumber(cabNumber);
        return new ResponseEntity<>(driverResponse,HttpStatus.OK);
    }
    @GetMapping("/get_all_bookings")
    public ResponseEntity<List<Booking>> getAllBookings(@RequestParam String username){
        List<Booking> driverResponse=driverService.listAllBookings(username);
        return new ResponseEntity<>(driverResponse,HttpStatus.OK);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<DriverResponse>deleteDriver(@RequestParam String username){
        DriverResponse driverResponse=driverService.delete(username);
        return new ResponseEntity<>(driverResponse,HttpStatus.OK);
    }
    @PutMapping("/update_details")
    public ResponseEntity<DriverResponse>updateDriver(@RequestParam String username,@RequestBody DriverRequest driverRequest){
        DriverResponse driverResponse=driverService.updateDriver(username,driverRequest);
        return new ResponseEntity<>(driverResponse,HttpStatus.ACCEPTED);
    }
}
