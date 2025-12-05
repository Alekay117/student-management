package com.example.studentmanagement.dto;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {
    private T data;
    private int httpStatus;
    private String message;

    public static <T> ApiResponse<T> of(T data, HttpStatus status, String message) {
        return ApiResponse.<T>builder()
                .data(data)
                .httpStatus(status.value())
                .message(message)
                .build();
    }
}
