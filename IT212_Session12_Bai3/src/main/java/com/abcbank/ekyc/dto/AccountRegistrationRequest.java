package com.abcbank.ekyc.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

/**
 * DTO chứa thông tin yêu cầu đăng ký mở tài khoản cơ bản từ khách hàng qua luồng eKYC.
 * Thực hiện kiểm tra tính hợp lệ dữ liệu đầu vào.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRegistrationRequest {

    /**
     * Họ tên đầy đủ của khách hàng. Không được để trống.
     */
    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    /**
     * Số điện thoại liên hệ của khách hàng.
     * Bắt buộc có định dạng 10 chữ số hợp lệ của các nhà mạng viễn thông Việt Nam.
     */
    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(
        regexp = "^(0[3|5|7|8|9])([0-9]{8})$", 
        message = "Số điện thoại không đúng định dạng Việt Nam (10 chữ số, bắt đầu bằng 03, 05, 07, 08, hoặc 09)"
    )
    private String phone;

    /**
     * Địa chỉ Email liên hệ của khách hàng.
     * Bắt buộc có định dạng email hợp lệ.
     */
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Địa chỉ email không đúng định dạng")
    private String email;

    /**
     * Số Căn cước công dân (CCCD) định danh của khách hàng.
     * Bắt buộc phải có đúng 12 ký tự số.
     */
    @NotBlank(message = "Số CCCD không được để trống")
    @Pattern(
        regexp = "^[0-9]{12}$", 
        message = "Số CCCD phải chứa đúng 12 chữ số"
    )
    private String citizenId;
}
