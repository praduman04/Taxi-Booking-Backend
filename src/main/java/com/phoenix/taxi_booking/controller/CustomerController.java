package com.phoenix.taxi_booking.controller;

import com.phoenix.taxi_booking.dto.Response.CustomerResponse;
import com.phoenix.taxi_booking.dto.request.CustomerRequest;
import com.phoenix.taxi_booking.enums.Gender;
import com.phoenix.taxi_booking.models.Customer;
import com.phoenix.taxi_booking.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    CustomerService customerService;
    @PostMapping("/addCustomer")
    public ResponseEntity<CustomerResponse> addCustomer(@RequestBody CustomerRequest customer){
        CustomerResponse newCustomer= customerService.addCustomer(customer);
        return new ResponseEntity<>(newCustomer, HttpStatus.CREATED);
    }
    @GetMapping("/get_by_username")
    public ResponseEntity<CustomerResponse>getByUsername(@RequestParam String username){
        CustomerResponse customerResponse=customerService.findByUsername(username);
        return new ResponseEntity<>(customerResponse,HttpStatus.OK);
    }
    @GetMapping("/get/customer/{id}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable("id") int id){
        CustomerResponse customer=customerService.getCustomerById(id);
        return  new ResponseEntity<>(customer,HttpStatus.OK);
    }
    @GetMapping("/get/byName/{name}")
    public ResponseEntity<List<CustomerResponse>> getByName(@PathVariable("name") String name){
        List<CustomerResponse> customerResponses=customerService.findByName(name);
        return new ResponseEntity<>(customerResponses,HttpStatus.OK);
    }
    @GetMapping("/get/by/nameAndAge")
    public ResponseEntity<List<CustomerResponse>>getByNameAndAge(@RequestParam("gender")Gender gender, @RequestParam("age") int age){
        List<CustomerResponse>customerResponses=customerService.findByGenderAndAge(gender,age);
        return new ResponseEntity<>(customerResponses,HttpStatus.OK);
    }
    @PutMapping("/update_data")
    public ResponseEntity<CustomerResponse>updateData(@RequestParam String username,@RequestBody CustomerRequest customerRequest){
        CustomerResponse customerResponse=customerService.updateCustomerData(username,customerRequest);
        return new ResponseEntity<>(customerResponse,HttpStatus.ACCEPTED);
    }
    @DeleteMapping("/delete_customer")
    public ResponseEntity<CustomerResponse>deleteCustomer(@RequestParam String username){
        CustomerResponse customerResponse=customerService.deleteCustomer(username);
        return new ResponseEntity<>(customerResponse,HttpStatus.ACCEPTED);

    }
}
