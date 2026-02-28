package com.example.serviceA.dto;

import lombok.Data;

@Data
public class UserRequest {
    Long id;
    String name;
    String email;
}
