package com.codewithsky.store.dtos;

import lombok.Data;

@Data
public class RegisterUserRequest {
    private Integer ID;
    private String NAME;
    private String EMAIL;
    private String PASSWORD;
}
