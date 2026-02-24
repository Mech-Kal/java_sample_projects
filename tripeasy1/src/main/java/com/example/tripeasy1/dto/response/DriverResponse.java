package com.example.tripeasy1.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class DriverResponse {
    private String name;
    private int age;
    private String emailId;
}
