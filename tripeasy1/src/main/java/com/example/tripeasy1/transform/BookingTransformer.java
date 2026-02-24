package com.example.tripeasy1.transform;

import com.example.tripeasy1.Enum.TripStatus;
import com.example.tripeasy1.dto.request.BookingRequest;
import com.example.tripeasy1.dto.response.BookingResponse;
import com.example.tripeasy1.model.Booking;
import com.example.tripeasy1.model.Cab;
import com.example.tripeasy1.model.Customer;
import com.example.tripeasy1.model.Driver;

public class BookingTransformer {
    public static Booking bookingRequestToBooking(BookingRequest bookingRequest, double perKmRate) {
        return Booking.builder()
                .pickUp(bookingRequest.getPickup())
                .destination(bookingRequest.getDestination())
                .tripDistanceInKm(bookingRequest.getTripDistanceInKm())
                .tripStatus(TripStatus.In_PROGRESS)
                .billAmount(bookingRequest.getTripDistanceInKm() * perKmRate)
                .build();
    }
    public static BookingResponse BookingToBookingResponse(
            Booking booking,
            Customer customer,
            Cab cab,
            Driver driver
    ) {
        return BookingResponse.builder()
                .pickup(booking.getPickUp())
                .destination(booking.getDestination())
                .tripDistanceInKm(booking.getTripDistanceInKm())
                .tripStatus(booking.getTripStatus())
                .billAmount(booking.getBillAmount())
                .bookedAt(booking.getBookedAt())
                .lastUpdatedAt(booking.getLastUpdateAt())
                .customer(CustomerTransformer.CustomerToCustomerResponse(customer))
                .cab(CabTransformer.cabToCabResponse(cab, driver))
                .build();
    }


}
