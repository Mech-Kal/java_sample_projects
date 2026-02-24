package com.example.tripeasy1.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BookingRequest {

    private String pickup;
    private String destination;
    private double tripDistanceInKm;
}

