package com.example.tripeasy1.service;

import com.example.tripeasy1.dto.request.DriverRequest;
import com.example.tripeasy1.dto.response.DriverResponse;
import com.example.tripeasy1.model.Driver;
import com.example.tripeasy1.repository.DriverRepository;
import com.example.tripeasy1.transform.DriverTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DriverService {

    @Autowired
    DriverRepository driverRepository;

    public DriverResponse AddDriver(DriverRequest driverRequest) {
        Driver driver = DriverTransformer.DriverRequestToDriver(driverRequest);
        Driver saved = driverRepository.save(driver);
        DriverResponse driverResponse = DriverTransformer.DriverToDriverResponse(saved);
        return driverResponse;
    }
    public DriverResponse getDriverById(int driverId) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found with ID: " + driverId));

        return DriverTransformer.DriverToDriverResponse(driver);
    }

    public DriverResponse getDriverByEmail(String emailId) {
        Driver driver = driverRepository.findByEmailId(emailId);

        if (driver == null) {
            throw new RuntimeException("Driver not found with email: " + emailId);
        }

        return DriverTransformer.DriverToDriverResponse(driver);
    }

}
