package com.expensetracker.api.request;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
}
