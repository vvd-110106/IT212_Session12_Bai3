package com.abcbank.ekyc.service;

import com.abcbank.ekyc.dto.AccountRegistrationRequest;
import com.abcbank.ekyc.dto.AccountRegistrationResponse;

/**
 * Interface định nghĩa các nghiệp vụ liên quan đến việc mở tài khoản eKYC.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
public interface AccountService {

    /**
     * Thực hiện quy trình đăng ký mở tài khoản cơ bản trực tuyến qua eKYC.
     * Kiểm tra tính trùng lặp thông tin, sinh số tài khoản ngân hàng và lưu trữ thông tin khách hàng.
     * 
     * @param request thông tin đăng ký chứa fullName, phone, email, citizenId
     * @return DTO kết quả chứa accountId, accountNumber, status
     * @throws IllegalArgumentException nếu vi phạm quy tắc trùng lặp thông tin (SĐT hoặc CCCD đã tồn tại)
     */
    AccountRegistrationResponse registerAccount(AccountRegistrationRequest request);
}
