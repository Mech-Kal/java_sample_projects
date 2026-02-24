package com.example.tripeasy1.controller;

import com.example.tripeasy1.dto.request.CabRequest;
import com.example.tripeasy1.dto.response.CabResponse;
import com.example.tripeasy1.service.CabService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cab")
public class CabController {
    @Autowired
    CabService cabService;

    @PostMapping("/register/driver/{driverId}")
    public CabResponse registerCab (@RequestBody CabRequest cabRequest,
                                    @PathVariable("driverId") int driverId){
        return cabService.registerCab(cabRequest, driverId);
    }
}
