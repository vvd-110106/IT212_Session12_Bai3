package com.abcbank.ekyc.controller;

import com.abcbank.ekyc.dto.AccountRegistrationRequest;
import com.abcbank.ekyc.dto.AccountRegistrationResponse;
import com.abcbank.ekyc.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller cung cấp các API RESTful phục vụ cho quy trình nghiệp vụ eKYC.
 * Lớp điều khiển chính tiếp nhận yêu cầu từ client di động (Mobile App) hoặc kênh Web.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1/ekyc")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    /**
     * API tiếp nhận yêu cầu đăng ký mở tài khoản ngân hàng trực tuyến cơ bản qua eKYC.
     * Áp dụng cơ chế Data Validation tự động trước khi chuyển vào lớp nghiệp vụ xử lý.
     * 
     * @param request dữ liệu yêu cầu đăng ký mở tài khoản
     * @return một ResponseEntity chứa thông tin AccountRegistrationResponse và mã HTTP 201 Created
     */
    @PostMapping("/register")
    public ResponseEntity<AccountRegistrationResponse> registerAccount(
            @Valid @RequestBody AccountRegistrationRequest request) {
        
        // Gọi lớp service để thực hiện logic xử lý mở tài khoản
        AccountRegistrationResponse response = accountService.registerAccount(request);
        
        // Trả về kết quả thành công kèm HTTP status 201 Created
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
