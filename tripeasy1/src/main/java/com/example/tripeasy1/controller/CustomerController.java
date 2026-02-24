package com.example.tripeasy1.controller;

import com.example.tripeasy1.Enum.Gender;
import com.example.tripeasy1.dto.request.CustomerRequest;
import com.example.tripeasy1.dto.response.CustomerResponse;
import com.example.tripeasy1.model.Customer;
import com.example.tripeasy1.service.CustomerService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping("/add")
    public CustomerResponse addCustomer(@RequestBody CustomerRequest customerRequest){
        return customerService.addCustomer(customerRequest);
    }
    @GetMapping("/get/{id}")
    public CustomerResponse getCustomer(@PathVariable("id") int customerId){
        return customerService.getCUstomer(customerId);
    }

    @GetMapping("get/gender/{gender}")
    public List<CustomerResponse> getAllByGender(@PathVariable("gender") Gender gender){
        return customerService.getAllByGender(gender);
    }

    // GET customer by age and gender
    @GetMapping("/get")
    public List<CustomerResponse> getAllByGenderAndAge(@RequestParam("age") int age,
                                                       @RequestParam("gender") Gender gender){
        return customerService.getAllByGenderAndAge(age, gender);
    }

//    // GET customer by age and gender                                                             for hql
//    @GetMapping("/get_by_gender_and_age_greater_than")
//    public List<CustomerResponse> getAllByGenderAndAgeGreaterThan(@RequestParam("age") int age,
//                                                       @RequestParam("gender") Gender gender){
//        return customerService.getAllByGenderAndAgeGreaterThan(gender, age);
//    }

    // GET customer by age and gender                                                               for sql
    @GetMapping("/get_by_gender_and_age_greater_than")
    public List<CustomerResponse> getAllByGenderAndAgeGreaterThan(@RequestParam("age") int age,
                                                                  @RequestParam("gender") String gender){
        return customerService.getAllByGenderAndAgeGreaterThan(gender, age);
    }

}
