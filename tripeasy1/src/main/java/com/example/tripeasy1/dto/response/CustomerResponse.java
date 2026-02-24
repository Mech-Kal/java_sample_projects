package com.example.tripeasy1.dto.response;


import com.example.tripeasy1.Enum.Gender;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CustomerResponse {

    private String name;
    private int age;
    private String emailId;


}
