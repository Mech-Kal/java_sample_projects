package com.example.tripeasy1.transform;

import com.example.tripeasy1.dto.request.CabRequest;
import com.example.tripeasy1.dto.response.CabResponse;
import com.example.tripeasy1.model.Cab;
import com.example.tripeasy1.model.Driver;

public class CabTransformer {

    public static Cab cabRequestToCab(CabRequest cabRequest) {
        return Cab.builder()
                .cabNumber(cabRequest.getCabNumber())
                .cabModel(cabRequest.getCabModel())
                .perKmRate(cabRequest.getPerKmRate())
                .available(true)
                .build();
    }

    public static CabResponse cabToCabResponse(Cab cab, Driver driver) {
        return CabResponse.builder()
                .cabNumber(cab.getCabNumber())
                .cabModel(cab.getCabModel())
                .perKmRate(cab.getPerKmRate())
                .available(cab.getAvailable())
                .driver(DriverTransformer.DriverToDriverResponse(driver))
                .build();
    }


}
