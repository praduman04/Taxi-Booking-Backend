package com.phoenix.taxi_booking.transformer;

import java.util.ArrayList;

import com.phoenix.taxi_booking.dto.Response.CustomerResponse;
import com.phoenix.taxi_booking.dto.request.CustomerRequest;
import com.phoenix.taxi_booking.models.Customer;

public class CustomerTransformer {
    public  static Customer coustomerRequestToCustomer(CustomerRequest customerRequest){
        return Customer.builder()
                .username(customerRequest.getUsername())
                .password(customerRequest.getPassword())
                .name(customerRequest.getName())
                .age(customerRequest.getAge())
                .role("user")
                .emailId(customerRequest.getEmailId())
                .bookings(new ArrayList<>())
                .gender(customerRequest.getGender())
                .build();
    }
    public  static CustomerResponse customerToCustomerResponse(Customer customer){
        return CustomerResponse.builder()
                .username(customer.getUsername())
                .password(customer.getPassword())
                .name(customer.getName())
                .emailId(customer.getEmailId())
                .age(customer.getAge())
                .role(customer.getRole())
                .gender(customer.getGender())
                .build();

    }
    public static void updateCustomerFromRequest(Customer customer, CustomerRequest request) {
        if(request.getUsername()!=null){
            customer.setUsername(request.getUsername());
        }
        if(request.getPassword()!=null){
            customer.setPassword(request.getPassword());
        }
        if (request.getName() != null) {
            customer.setName(request.getName());
        }
        if(request.getEmailId()!=null){
            customer.setEmailId(request.getEmailId());
        }

        if (request.getGender() != null) {
            customer.setGender(request.getGender());
        }

    }
}
