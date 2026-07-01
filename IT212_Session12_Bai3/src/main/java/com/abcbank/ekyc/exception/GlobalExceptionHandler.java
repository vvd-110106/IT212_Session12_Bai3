package com.abcbank.ekyc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Lớp xử lý ngoại lệ tập trung toàn cục (Global Exception Handler) cho toàn bộ ứng dụng.
 * Tự động bắt giữ và định dạng lại các ngoại lệ hệ thống hoặc nghiệp vụ thành cấu trúc JSON chuẩn.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Xử lý ngoại lệ khi dữ liệu đầu vào không vượt qua bộ kiểm tra Validation (@Valid).
     * Trả về mã lỗi 400 Bad Request kèm mô tả lỗi chi tiết của từng trường dữ liệu.
     * 
     * @param ex ngoại lệ bắt được từ Spring validation
     * @return một ResponseEntity chứa cấu trúc ErrorResponse
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        
        // Duyệt qua danh sách các trường bị lỗi và đưa vào map kết quả
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        // Tạo đối tượng phản hồi lỗi chuẩn hóa
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Validation Failed")
                .message("Dữ liệu đầu vào không hợp lệ. Vui lòng kiểm tra lại các trường thông tin.")
                .fieldErrors(errors)
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Xử lý ngoại lệ IllegalArgumentException xảy ra do vi phạm quy tắc nghiệp vụ.
     * Ví dụ: Số điện thoại hoặc số CCCD đã tồn tại trong hệ thống.
     * 
     * @param ex ngoại lệ nghiệp vụ bắt được
     * @return một ResponseEntity chứa cấu trúc ErrorResponse và mã lỗi 400 Bad Request
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Business Rule Violation")
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Xử lý tất cả các ngoại lệ chưa được khai báo xử lý cụ thể trước đó.
     * Ngăn chặn rò rỉ thông tin chi tiết của hệ thống cho người dùng cuối, trả về lỗi 500 Internal Server Error.
     * 
     * @param ex ngoại lệ hệ thống chung
     * @return một ResponseEntity chứa cấu trúc ErrorResponse
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAllExceptions(Exception ex) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("Internal Server Error")
                .message("Đã xảy ra lỗi hệ thống nghiêm trọng. Vui lòng liên hệ quản trị viên.")
                .build();

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
