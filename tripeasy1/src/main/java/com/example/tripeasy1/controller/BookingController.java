package com.example.tripeasy1.controller;

import com.example.tripeasy1.dto.request.BookingRequest;
import com.example.tripeasy1.dto.response.BookingResponse;
import com.example.tripeasy1.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {
    @Autowired
    BookingService bookingService;

    @PostMapping("/book/customer/{customerId}")
    public BookingResponse bookCab(@RequestBody BookingRequest bookingRequest,
                                   @PathVariable("customerId") int customerId) {
        return bookingService.bookCab(bookingRequest, customerId);
    }



}
