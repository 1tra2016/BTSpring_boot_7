package com.example.demo.dto.wrapper;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse<T> {

    private String status;   // SUCCESS | ERROR
    private String message;  // Mô tả chung
    private T data;          // Dữ liệu trả về (hoặc lỗi chi tiết)
}