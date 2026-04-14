package com.insurepro_backend.customer.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class CustomerRequestDTO {

    private Long userId;
    private String name;
    private LocalDate dob;
    private String contactInfo;
}