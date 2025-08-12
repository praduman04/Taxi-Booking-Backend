package com.phoenix.taxi_booking.service;

import com.phoenix.taxi_booking.Exception.CustomerNotFound;
import com.phoenix.taxi_booking.dto.Response.CustomerResponse;
import com.phoenix.taxi_booking.dto.request.CustomerRequest;
import com.phoenix.taxi_booking.enums.Gender;
import com.phoenix.taxi_booking.models.Customer;
import com.phoenix.taxi_booking.repository.CustomerRepo;
import com.phoenix.taxi_booking.transformer.CustomerTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    CustomerRepo customerRepo;
    public CustomerResponse addCustomer(CustomerRequest customerRequest){
        Customer customer= CustomerTransformer.coustomerRequestToCustomer(customerRequest);
        Customer savedCustomer=customerRepo.save(customer);
        CustomerResponse addedCustomer=CustomerTransformer.customerToCustomerResponse(savedCustomer);
        return  addedCustomer;
    }
    public CustomerResponse findByUsername(String username){
        Optional<Customer> customer= customerRepo.findByUsername(username);
        if(customer.isEmpty()){
            throw new CustomerNotFound("Invalid customer username");
        }

        return CustomerTransformer.customerToCustomerResponse(customer.get());
    }
    public CustomerResponse getCustomerById(int id){
        Optional<Customer> customer=customerRepo.findById(id);
        if(customer.isEmpty()){
            throw new CustomerNotFound("Invalid customer id");
        }

        return CustomerTransformer.customerToCustomerResponse(customer.get());
    }
    public List<CustomerResponse>findByName(String name){
        List<Customer> customersList=customerRepo.findByName(name);
        List<CustomerResponse>customerResponses=new ArrayList<>();
        for(Customer customer:customersList){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));
        }
        return customerResponses;
    }
    public  List<CustomerResponse>findByGenderAndAge(Gender gender,int age){
        List<Customer>customerList=customerRepo.findByGenderAndAge(gender,age);
        List<CustomerResponse>customerResponses=new ArrayList<>();
        for(Customer customer:customerList){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));
        }
        return customerResponses;
    }
    @Transactional
    public CustomerResponse updateCustomerData( String username, CustomerRequest customerRequest){

        Optional<Customer> customer= customerRepo.findByUsername(username);
        if(customer.isEmpty()){
            throw new CustomerNotFound("Invalid customer username");
        }
        Customer customerData=customer.get();
        CustomerTransformer.updateCustomerFromRequest(customerData,customerRequest);
        customerRepo.save(customerData);
        return CustomerTransformer.customerToCustomerResponse(customerData);
    }
    @Transactional
    public CustomerResponse deleteCustomer(String username){
        Optional<Customer> customer= customerRepo.findByUsername(username);
        if(customer.isEmpty()){
            throw new CustomerNotFound("Invalid customer username");
        }
        Customer customerData=customer.get();
        customerRepo.delete(customerData);
        return CustomerTransformer.customerToCustomerResponse(customerData);
    }
}
