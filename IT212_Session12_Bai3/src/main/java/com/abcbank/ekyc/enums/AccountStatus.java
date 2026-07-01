package com.abcbank.ekyc.enums;

/**
 * Định nghĩa các trạng thái của tài khoản eKYC.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
public enum AccountStatus {
    /**
     * Tài khoản đang chờ phê duyệt hoặc kiểm tra thông tin bổ sung.
     */
    PENDING,

    /**
     * Tài khoản đã hoạt động, sẵn sàng giao dịch.
     */
    ACTIVE
}
