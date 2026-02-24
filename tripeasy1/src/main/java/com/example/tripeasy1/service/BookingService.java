package com.example.tripeasy1.service;

import com.example.tripeasy1.dto.request.BookingRequest;
import com.example.tripeasy1.dto.response.BookingResponse;
import com.example.tripeasy1.exception.CabUnavailableException;
import com.example.tripeasy1.exception.CustomerNotFoundException;
import com.example.tripeasy1.model.Booking;
import com.example.tripeasy1.model.Cab;
import com.example.tripeasy1.model.Customer;
import com.example.tripeasy1.model.Driver;
import com.example.tripeasy1.repository.BookingRepository;
import com.example.tripeasy1.repository.CabRepository;
import com.example.tripeasy1.repository.CustomerRepository;
import com.example.tripeasy1.repository.DriverRepository;
import com.example.tripeasy1.transform.BookingTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookingService {
    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    CabRepository cabRepository;

    @Autowired
    DriverRepository driverRepository;

    @Autowired
    JavaMailSender mailSender;



    public BookingResponse bookCab(BookingRequest bookingRequest, int customerId) {

        Optional<Customer> optionalCustomer = customerRepository.findById(customerId);

        if (optionalCustomer.isEmpty()) {
            throw new CustomerNotFoundException("Invalid customer Id");
        }

        Customer customer = optionalCustomer.get();
        Cab availableCab = cabRepository.getAvailableCabRandomly();
        if (availableCab == null) {
            throw new CabUnavailableException("Sorry! No cabs available");
        }


        // 1. Convert request → Booking entity
        Booking booking = BookingTransformer.bookingRequestToBooking(
                bookingRequest,
                availableCab.getPerKmRate()
        );
        Booking savedBooking = bookingRepository.save(booking);
        availableCab.setAvailable(false);
        customer.getBookings().add(savedBooking);
        Driver driver = driverRepository.getDriverByCabId(availableCab.getCabId());
        driver.getBookings().add(savedBooking);

        Customer savedCustomer = customerRepository.save(customer);
        Driver savedDriver = driverRepository.save(driver);

        sendEmail(savedCustomer);

        return BookingTransformer.BookingToBookingResponse(savedBooking, savedCustomer, availableCab, savedDriver);

    }
    public void sendEmail(Customer customer) {

        String text = "Congragulation "+customer.getName()+" your cab is booked";
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(customer.getEmailId());
        mailMessage.setSubject("Cab booked");
        mailMessage.setText(text);
        mailMessage.setFrom("jatingkwd@gmail.com");

        mailSender.send(mailMessage);
    }
}
