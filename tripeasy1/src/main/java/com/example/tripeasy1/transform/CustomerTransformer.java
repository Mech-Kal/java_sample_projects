package com.example.tripeasy1.transform;

import com.example.tripeasy1.dto.request.CustomerRequest;
import com.example.tripeasy1.dto.response.CustomerResponse;
import com.example.tripeasy1.model.Customer;

public class CustomerTransformer {

    public static Customer CustomerRequestToCustomer(CustomerRequest customerRequest){
//        Customer customer = new Customer();
//        customer.setName(customerRequest.getName());
//        customer.setAge(customerRequest.getAge());
//        customer.setEmailId(customerRequest.getEmailId());
//        customer.setGender(customerRequest.getGender());

        Customer customer = Customer.builder()
                .name(customerRequest.getName())
                .age(customerRequest.getAge())
                .emailId(customerRequest.getEmailId())
                .gender(customerRequest.getGender())
                .build();

        return customer;

    }

    public static CustomerResponse CustomerToCustomerResponse(Customer saved){
        CustomerResponse response = CustomerResponse.builder()
                .name(saved.getName())
                .age(saved.getAge())
                .emailId(saved.getEmailId())
                .build();

        return response;

    }

}

