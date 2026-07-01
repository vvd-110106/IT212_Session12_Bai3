package com.abcbank.ekyc.repository;

import com.abcbank.ekyc.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Lớp Repository quản lý thao tác truy vấn cơ sở dữ liệu cho thực thể Account.
 * Kế thừa JpaRepository để cung cấp đầy đủ các thao tác CRUD cơ bản.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, String> {

    /**
     * Tìm kiếm thông tin tài khoản bằng số điện thoại.
     * 
     * @param phone số điện thoại đăng ký cần tìm
     * @return một Optional chứa thông tin Account nếu tìm thấy, hoặc Optional rỗng
     */
    Optional<Account> findByPhone(String phone);

    /**
     * Tìm kiếm thông tin tài khoản bằng số CCCD.
     * 
     * @param citizenId số CCCD cần tìm kiếm
     * @return một Optional chứa thông tin Account nếu tìm thấy, hoặc Optional rỗng
     */
    Optional<Account> findByCitizenId(String citizenId);

    /**
     * Kiểm tra số điện thoại đã đăng ký tài khoản trên hệ thống hay chưa.
     * 
     * @param phone số điện thoại cần kiểm tra
     * @return true nếu số điện thoại đã tồn tại, false nếu ngược lại
     */
    boolean existsByPhone(String phone);

    /**
     * Kiểm tra số CCCD đã đăng ký tài khoản trên hệ thống hay chưa.
     * 
     * @param citizenId số CCCD cần kiểm tra
     * @return true nếu số CCCD đã tồn tại, false nếu ngược lại
     */
    boolean existsByCitizenId(String citizenId);
}
