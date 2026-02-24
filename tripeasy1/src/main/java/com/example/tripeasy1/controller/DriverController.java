package com.example.tripeasy1.controller;


import com.example.tripeasy1.dto.request.DriverRequest;
import com.example.tripeasy1.dto.response.DriverResponse;
import com.example.tripeasy1.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/driver")
public class DriverController {
    @Autowired
    DriverService driverService;

    @PostMapping("/add")
    public  DriverResponse AddDriver(@RequestBody DriverRequest driverRequest){
        return driverService.AddDriver(driverRequest);
    }
    @GetMapping("/id/{driverId}")
    public DriverResponse getDriverById(@PathVariable int driverId) {
        return driverService.getDriverById(driverId);
    }

    @GetMapping("/email/{emailId}")
    public DriverResponse getDriverByEmail(@PathVariable String emailId) {
        return driverService.getDriverByEmail(emailId);
    }

}
