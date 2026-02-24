package com.example.tripeasy1.service;

import com.example.tripeasy1.dto.request.CabRequest;
import com.example.tripeasy1.dto.response.CabResponse;
import com.example.tripeasy1.exception.DriverNotFoundException;
import com.example.tripeasy1.model.Cab;
import com.example.tripeasy1.model.Driver;
import com.example.tripeasy1.repository.CabRepository;
import com.example.tripeasy1.repository.DriverRepository;
import com.example.tripeasy1.transform.CabTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CabService {
    @Autowired
    DriverRepository driverRepository;

    public CabResponse registerCab(CabRequest cabRequest, int driverId) {

        Optional<Driver> optionalDriver = driverRepository.findById(driverId);

        if (optionalDriver.isEmpty()) {
            throw new DriverNotFoundException("Invalid Driver Id!");
        }

        Driver driver = optionalDriver.get();

        Cab cab = CabTransformer.cabRequestToCab(cabRequest);

        driver.setCab(cab); // Set cab in driver (One-to-One)
        Driver savedDriver = driverRepository.save(driver); // Saves both driver and cab

        return CabTransformer.cabToCabResponse(savedDriver.getCab(), savedDriver);
    }

}
