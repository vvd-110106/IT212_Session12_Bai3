package com.abcbank.ekyc.service.impl;

import com.abcbank.ekyc.dto.AccountRegistrationRequest;
import com.abcbank.ekyc.dto.AccountRegistrationResponse;
import com.abcbank.ekyc.entity.Account;
import com.abcbank.ekyc.enums.AccountStatus;
import com.abcbank.ekyc.repository.AccountRepository;
import com.abcbank.ekyc.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;
import java.util.UUID;

/**
 * Hiện thực hóa nghiệp vụ đăng ký mở tài khoản eKYC.
 * Thực hiện kiểm tra ràng buộc, mã hóa/tạo thông tin và ghi nhận bản ghi.
 * 
 * @author Senior Backend Developer
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final Random random = new Random();

    /**
     * Thực hiện quy trình đăng ký mở tài khoản cơ bản trực tuyến qua eKYC.
     * 
     * @param request thông tin đăng ký chứa fullName, phone, email, citizenId
     * @return DTO kết quả đăng ký
     */
    @Override
    @Transactional
    public AccountRegistrationResponse registerAccount(AccountRegistrationRequest request) {
        
        // 1. Kiểm tra trùng lặp Số điện thoại (Quy tắc nghiệp vụ: Mỗi số điện thoại chỉ liên kết 1 tài khoản)
        if (accountRepository.existsByPhone(request.getPhone())) {
            throw new IllegalArgumentException("Số điện thoại này đã được đăng ký tài khoản trên hệ thống.");
        }

        // 2. Kiểm tra trùng lặp Số CCCD (Quy tắc nghiệp vụ: Mỗi công dân chỉ được định danh mở một CIF duy nhất tại ABC Bank)
        if (accountRepository.existsByCitizenId(request.getCitizenId())) {
            throw new IllegalArgumentException("Số CCCD này đã được sử dụng để mở tài khoản trước đó.");
        }

        // 3. Sinh mã định danh tài khoản duy nhất (UUID)
        String accountId = UUID.randomUUID().toString();

        // 4. Sinh Số tài khoản ngân hàng ngẫu nhiên (gồm 10 chữ số, bắt đầu bằng đầu số đẹp "99" đại diện cho Ngân hàng số ABC)
        String accountNumber = generateAccountNumber();

        // 5. Xác định trạng thái tài khoản
        // Nghiệp vụ thực tế: 
        // - Trạng thái là ACTIVE nếu qua bước định danh hoàn hảo (Auto-Approve).
        // - Trạng thái là PENDING nếu rơi vào vùng xám (Grey Zone) cần nhân viên Ops duyệt thủ công (Manual Review).
        // Để demo trực quan: Nếu họ tên bắt đầu bằng chữ "Test", hệ thống sẽ chuyển sang PENDING để kiểm tra, còn lại là ACTIVE.
        AccountStatus accountStatus = AccountStatus.ACTIVE;
        if (request.getFullName().trim().toLowerCase().startsWith("test")) {
            accountStatus = AccountStatus.PENDING;
        }

        // 6. Xây dựng thực thể Account từ DTO Request để lưu trữ vào DB
        Account account = Account.builder()
                .accountId(accountId)
                .fullName(request.getFullName().trim())
                .phone(request.getPhone().trim())
                .email(request.getEmail().trim())
                .citizenId(request.getCitizenId().trim())
                .accountNumber(accountNumber)
                .status(accountStatus)
                .build();

        // 7. Lưu thực thể vào database thông qua Repository
        Account savedAccount = accountRepository.save(account);

        // 8. Chuyển đổi thực thể đã lưu thành DTO Response để trả về Client
        return AccountRegistrationResponse.builder()
                .accountId(savedAccount.getAccountId())
                .accountNumber(savedAccount.getAccountNumber())
                .status(savedAccount.getStatus())
                .build();
    }

    /**
     * Hàm phụ trợ sinh số tài khoản ngân hàng ngẫu nhiên gồm 10 chữ số, bắt đầu bằng "99".
     * Kiểm tra trùng lặp số tài khoản trước khi trả về để đảm bảo tính duy nhất.
     * 
     * @return một chuỗi số tài khoản ngân hàng duy nhất gồm 10 chữ số
     */
    private String generateAccountNumber() {
        String prefix = "99";
        String accountNumber;
        boolean isDuplicate;
        int maxAttempts = 10;
        int attempt = 0;

        do {
            // Sinh 8 chữ số ngẫu nhiên tiếp theo
            long numberPart = 10000000L + random.nextInt(90000000);
            accountNumber = prefix + numberPart;
            
            // Truy vấn database xem số tài khoản này đã có người sở hữu chưa
            isDuplicate = accountRepository.findAll().stream()
                    .anyMatch(acc -> acc.getAccountNumber().equals(accountNumber));
            
            attempt++;
            if (attempt >= maxAttempts) {
                // Đề phòng trường hợp hiếm gặp bị nghẽn ngẫu nhiên
                accountNumber = prefix + System.currentTimeMillis() % 100000000L;
                break;
            }
        } while (isDuplicate);

        return accountNumber;
    }
}
