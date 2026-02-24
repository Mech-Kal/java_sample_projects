package com.example.tripeasy1.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
//@Table(name="driver_info")   (sets table name to driver_info)
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // Auto increment driverId
    private int driverId;
    @Column(name="first_name")
    private String name;
    private int age;

    @Column(unique = true, nullable = false)
    private String emailId;
    //private String address;

    @OneToMany(cascade = CascadeType.ALL)
    //@JoinColumn(name ="driver_id")
    List<Booking> bookings = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "cab_id")
    Cab cab;

}