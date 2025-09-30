package com.personasphere.server.dto.error;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor // A Lombok annotation to create a constructor with all fields
public class ErrorResponse {
    private String message;
}