package com.example.tripeasy1.service;


import com.example.tripeasy1.Enum.Gender;
import com.example.tripeasy1.dto.request.CustomerRequest;
import com.example.tripeasy1.dto.response.CustomerResponse;
import com.example.tripeasy1.exception.CustomerNotFoundException;
import com.example.tripeasy1.model.Customer;
import com.example.tripeasy1.repository.CustomerRepository;
import com.example.tripeasy1.transform.CustomerTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;
    public CustomerResponse addCustomer(CustomerRequest customerRequest) {

        // If you have bookings, handle them too
        // Save entity
        Customer customer = CustomerTransformer.CustomerRequestToCustomer(customerRequest);
        Customer saved = customerRepository.save(customer);
        // Convert Entity -> Response DTO
        CustomerResponse response = CustomerTransformer.CustomerToCustomerResponse(saved);

        return response;
    }

    public CustomerResponse getCUstomer(int customerId) {
        //return customerRepository.findById(customerId).orElse(null);
        //or
        Optional<Customer> optionalCustomer =  customerRepository.findById(customerId);
        if (optionalCustomer.isEmpty()){
            throw new CustomerNotFoundException("Invalid Customer Id");
        }
        Customer saved = optionalCustomer.get();
        CustomerResponse response = CustomerTransformer.CustomerToCustomerResponse(saved);

        return response;

    }


    public List<CustomerResponse> getAllByGender(Gender gender) {
        List<Customer> customers = customerRepository.findByGender(gender);
        // entity to response dto
        List<CustomerResponse> responses = new ArrayList<>();
        for(Customer customer: customers){
            responses.add(CustomerTransformer.CustomerToCustomerResponse(customer));
        }
        return responses;
    }

    public List<CustomerResponse> getAllByGenderAndAge(int age, Gender gender) {
        List<Customer> customers = customerRepository.findByGenderAndAge(gender, age);
        List<CustomerResponse> responses = new ArrayList<>();
        for(Customer customer: customers){
            responses.add(CustomerTransformer.CustomerToCustomerResponse(customer));
        }
        return responses;
    }
//  for HQL
//    public List<CustomerResponse> getAllByGenderAndAgeGreaterThan(Gender gender, int age) {
//        List<Customer> customers = customerRepository.findByGenderAndAgeGreaterThan(gender, age);
//        List<CustomerResponse> responses = new ArrayList<>();
//        for(Customer customer: customers){
//            responses.add(CustomerTransformer.CustomerToCustomerResponse(customer));
//        }
//        return responses;
//    }

    public List<CustomerResponse> getAllByGenderAndAgeGreaterThan(String gender, int age) {
        List<Customer> customers = customerRepository.findByGenderAndAgeGreaterThan(gender, age);
        List<CustomerResponse> responses = new ArrayList<>();
        for(Customer customer: customers){
            responses.add(CustomerTransformer.CustomerToCustomerResponse(customer));
        }
        return responses;
    }
}
