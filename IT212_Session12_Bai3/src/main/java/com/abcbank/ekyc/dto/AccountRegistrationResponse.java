package com.abcbank.ekyc.dto;

import com.abcbank.ekyc.enums.AccountStatus;
import lombok.*;

/**
 * DTO chứa thông tin kết quả phản hồi sau khi đăng ký mở tài khoản thành công.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRegistrationResponse {

    /**
     * Mã định danh tài khoản duy nhất được hệ thống sinh ra (UUID).
     */
    private String accountId;

    /**
     * Số tài khoản ngân hàng chính thức cấp cho khách hàng.
     */
    private String accountNumber;

    /**
     * Trạng thái hiện tại của tài khoản sau khi đăng ký (PENDING hoặc ACTIVE).
     */
    private AccountStatus status;
}
