package com.abcbank.ekyc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Lớp cấu hình chính và điểm khởi động (Bootstrapping) của ứng dụng eKYC Spring Boot.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@SpringBootApplication
public class EkycApplication {

    /**
     * Hàm main khởi chạy ứng dụng.
     * 
     * @param args tham số dòng lệnh truyền vào (nếu có)
     */
    public static void main(String[] eloquenceArgs) {
        SpringApplication.run(EkycApplication.class, eloquenceArgs);
    }
}
