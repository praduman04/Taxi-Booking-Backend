package com.phoenix.taxi_booking.controller;

import com.phoenix.taxi_booking.dto.Response.CabResponse;
import com.phoenix.taxi_booking.dto.request.CabRequest;
import com.phoenix.taxi_booking.service.CabService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cab")
public class CabController {
    @Autowired
    CabService cabService;
    @PostMapping("/add/{driverId}")
    public ResponseEntity<CabResponse> addCab(@RequestBody CabRequest cabRequest, @PathVariable("driverId") int driverId){
        CabResponse cabResponse=cabService.addCab(cabRequest,driverId);
        return new ResponseEntity<>(cabResponse, HttpStatus.CREATED);
    }

    @GetMapping("/get_cab_data")
    public ResponseEntity<CabResponse>getCabDataByCabId(@RequestParam int cabId){
        CabResponse cabResponse=cabService.getByCabId(cabId);
        return new ResponseEntity<>(cabResponse,HttpStatus.OK);
    }
    @GetMapping("/get_cab_data_by_Cab_number")
    public ResponseEntity<CabResponse>getCabDataByCabNumber(@RequestParam String cabNumber){
        CabResponse cabResponse=cabService.getByCabNumber(cabNumber);
        return new ResponseEntity<>(cabResponse,HttpStatus.OK);
    }
    @PutMapping("/update_cab_data")
    public ResponseEntity<CabResponse>updateCabData(@RequestParam int cabId,CabRequest cabRequest){
        CabResponse cabResponse=cabService.updateCab(cabId,cabRequest);
        return new ResponseEntity<>(cabResponse,HttpStatus.OK);

    }
    @DeleteMapping("/delete_cab")
    public ResponseEntity<CabResponse>deleteCab(@RequestParam int cabId){
        CabResponse cabResponse=cabService.deleteCab(cabId);
        return new ResponseEntity<>(cabResponse,HttpStatus.OK);
    }

}
