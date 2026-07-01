package com.abcbank.ekyc.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Lớp DTO chuẩn hóa cấu trúc phản hồi lỗi của các API trong hệ thống eKYC.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {

    /**
     * Thời gian xảy ra lỗi.
     */
    private LocalDateTime timestamp;

    /**
     * Mã trạng thái HTTP (HTTP status code).
     */
    private int status;

    /**
     * Tên mã lỗi hoặc tiêu đề lỗi ngắn gọn.
     */
    private String error;

    /**
     * Thông báo lỗi chi tiết.
     */
    private String message;

    /**
     * Danh sách lỗi chi tiết cho từng trường dữ liệu (áp dụng khi validation thất bại).
     */
    private Map<String, String> fieldErrors;
}
