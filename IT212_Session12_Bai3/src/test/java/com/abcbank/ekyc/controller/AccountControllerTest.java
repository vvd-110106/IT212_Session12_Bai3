package com.abcbank.ekyc.controller;

import com.abcbank.ekyc.dto.AccountRegistrationRequest;
import com.abcbank.ekyc.enums.AccountStatus;
import com.abcbank.ekyc.repository.AccountRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Lớp kiểm thử tích hợp (Integration Test) cho API Đăng ký tài khoản eKYC.
 * Xác minh tính hợp lệ của dữ liệu Validation và xử lý lỗi nghiệp vụ.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@SpringBootTest
@AutoConfigureMockMvc
public class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Dọn dẹp dữ liệu bảng accounts trong H2 database trước mỗi ca kiểm thử.
     */
    @BeforeEach
    public void setup() {
        accountRepository.deleteAll();
    }

    /**
     * Ca kiểm thử: Đăng ký tài khoản thành công với dữ liệu hợp lệ hoàn toàn.
     * Kỳ vọng: API trả về HTTP 201 Created và thông tin tài khoản hợp lệ, status ACTIVE.
     */
    @Test
    public void registerAccount_Success_ShouldReturnCreated() throws Exception {
        AccountRegistrationRequest request = AccountRegistrationRequest.builder()
                .fullName("Nguyen Van A")
                .phone("0987654321")
                .email("nva@gmail.com")
                .citizenId("123456789012")
                .build();

        mockMvc.perform(post("/api/v1/ekyc/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountId", notNullValue()))
                .andExpect(jsonPath("$.accountNumber", startsWith("99")))
                .andExpect(jsonPath("$.status", is(AccountStatus.ACTIVE.name())));
    }

    /**
     * Ca kiểm thử: Đăng ký tài khoản với họ tên bắt đầu bằng "Test".
     * Kỳ vọng: API trả về trạng thái PENDING (chờ duyệt thủ công) để giả lập vùng xám (Grey Zone).
     */
    @Test
    public void registerAccount_WithNameTest_ShouldReturnPendingStatus() throws Exception {
        AccountRegistrationRequest request = AccountRegistrationRequest.builder()
                .fullName("Test Khach Hang")
                .phone("0987654321")
                .email("test.kh@gmail.com")
                .citizenId("123456789012")
                .build();

        mockMvc.perform(post("/api/v1/ekyc/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountId", notNullValue()))
                .andExpect(jsonPath("$.status", is(AccountStatus.PENDING.name())));
    }

    /**
     * Ca kiểm thử: Dữ liệu đầu vào bị lỗi validation (số CCCD không đủ 12 chữ số, email sai định dạng).
     * Kỳ vọng: API trả về HTTP 400 Bad Request kèm thông báo lỗi chi tiết cho từng trường.
     */
    @Test
    public void registerAccount_InvalidData_ShouldReturnBadRequestWithValidationErrors() throws Exception {
        AccountRegistrationRequest request = AccountRegistrationRequest.builder()
                .fullName("") // Lỗi trống tên
                .phone("12345") // Lỗi định dạng phone Việt Nam
                .email("nva_gmail.com") // Lỗi định dạng email
                .citizenId("123456789") // Lỗi thiếu chữ số CCCD (chỉ có 9 số)
                .build();

        mockMvc.perform(post("/api/v1/ekyc/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error", is("Validation Failed")))
                .andExpect(jsonPath("$.fieldErrors.fullName", is("Họ tên không được để trống")))
                .andExpect(jsonPath("$.fieldErrors.phone", containsString("Số điện thoại không đúng định dạng")))
                .andExpect(jsonPath("$.fieldErrors.email", is("Địa chỉ email không đúng định dạng")))
                .andExpect(jsonPath("$.fieldErrors.citizenId", is("Số CCCD phải chứa đúng 12 chữ số")));
    }

    /**
     * Ca kiểm thử: Đăng ký tài khoản bị trùng lặp số CCCD đã tồn tại trong DB.
     * Kỳ vọng: API trả về HTTP 400 Bad Request kèm mã lỗi nghiệp vụ tương ứng.
     */
    @Test
    public void registerAccount_DuplicateCitizenId_ShouldReturnBadRequest() throws Exception {
        // Đăng ký tài khoản đầu tiên
        AccountRegistrationRequest request1 = AccountRegistrationRequest.builder()
                .fullName("Nguyen Van A")
                .phone("0987654321")
                .email("nva@gmail.com")
                .citizenId("123456789012")
                .build();

        mockMvc.perform(post("/api/v1/ekyc/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request1)))
                .andExpect(status().isCreated());

        // Đăng ký tài khoản thứ hai trùng CCCD nhưng khác SĐT
        AccountRegistrationRequest request2 = AccountRegistrationRequest.builder()
                .fullName("Nguyen Van B")
                .phone("0912345678")
                .email("nvb@gmail.com")
                .citizenId("123456789012") // Trùng CCCD
                .build();

        mockMvc.perform(post("/api/v1/ekyc/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request2)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error", is("Business Rule Violation")))
                .andExpect(jsonPath("$.message", containsString("Số CCCD này đã được sử dụng")));
    }
}
