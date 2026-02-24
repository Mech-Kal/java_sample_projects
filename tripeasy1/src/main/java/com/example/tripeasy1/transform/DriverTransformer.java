package com.example.tripeasy1.transform;

import com.example.tripeasy1.dto.request.DriverRequest;
import com.example.tripeasy1.dto.response.DriverResponse;
import com.example.tripeasy1.model.Driver;

public class DriverTransformer {
    public static Driver DriverRequestToDriver(DriverRequest driverRequest) {
        return Driver.builder()
                .name(driverRequest.getName())
                .age(driverRequest.getAge())
                .emailId(driverRequest.getEmailId())
                .build();
    }


    public static DriverResponse DriverToDriverResponse(Driver driver) {
        return DriverResponse.builder()
                .name(driver.getName())
                .age(driver.getAge())
                .emailId(driver.getEmailId())
                .build();
    }


}
