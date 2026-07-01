package com.abcbank.ekyc.entity;

import com.abcbank.ekyc.enums.AccountStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Thực thể đại diện cho thông tin tài khoản đăng ký eKYC trong cơ sở dữ liệu.
 * Ánh xạ tới bảng "accounts".
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    /**
     * Khóa chính của bảng, sử dụng kiểu String UUID để đảm bảo tính duy nhất toàn cục.
     */
    @Id
    @Column(name = "account_id", length = 36, nullable = false)
    private String accountId;

    /**
     * Họ và tên đầy đủ của khách hàng đăng ký mở tài khoản.
     */
    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    /**
     * Số điện thoại liên hệ của khách hàng. Phục vụ gửi mã OTP và liên kết dịch vụ.
     */
    @Column(name = "phone", unique = true, nullable = false, length = 15)
    private String phone;

    /**
     * Địa chỉ thư điện tử nhận thông tin xác nhận và hợp đồng điện tử.
     */
    @Column(name = "email", nullable = false, length = 100)
    private String email;

    /**
     * Số Căn cước công dân (CCCD) định danh của khách hàng gồm đúng 12 chữ số.
     */
    @Column(name = "citizen_id", unique = true, nullable = false, length = 12)
    private String citizenId;

    /**
     * Số tài khoản ngân hàng được sinh tự động sau khi đăng ký thành công.
     */
    @Column(name = "account_number", unique = true, nullable = false, length = 20)
    private String accountNumber;

    /**
     * Trạng thái hoạt động của tài khoản (PENDING hoặc ACTIVE).
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private AccountStatus status;

    /**
     * Thời gian khởi tạo bản ghi đăng ký.
     */
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Thời gian cập nhật thông tin bản ghi lần cuối cùng.
     */
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * Tự động khởi tạo thời gian khi bản ghi được thêm mới vào Database.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Tự động cập nhật thời gian sửa đổi trước khi ghi dữ liệu xuống Database.
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
