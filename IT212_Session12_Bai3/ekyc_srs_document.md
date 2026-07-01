# TÀI LIỆU ĐẶC TẢ YÊU CẦU PHẦN MỀM (SOFTWARE REQUIREMENTS SPECIFICATION - SRS)
## DỰ ÁN: SỐ HÓA QUY TRÌNH MỞ TÀI KHOẢN TRỰC TUYẾN QUA eKYC (ABC BANK)
### Chuẩn tài liệu: IEEE Std 830-1998

---

## PHẦN 1: INTRODUCTION (GIỚI THIỆU)

### 1.1 Purpose (Mục đích)
Tài liệu Đặc tả Yêu cầu Phần mềm (SRS) này xác định và mô tả chi tiết các yêu cầu chức năng (Functional Requirements) và phi chức năng (Non-Functional Requirements) cho hệ thống Mở tài khoản trực tuyến qua giải pháp định danh điện tử eKYC tại Ngân hàng số ABC Bank. 
Tài liệu này đóng vai trò là cơ sở pháp lý và kỹ thuật để:
*   Đội ngũ phát triển (Developers) thiết kế kiến trúc hệ thống và lập trình ứng dụng.
*   Đội ngũ kiểm thử chất lượng (QA/QC) xây dựng kịch bản kiểm thử (Test Cases) và nghiệm thu phần mềm.
*   Quản lý dự án (Project Managers) lập kế hoạch triển khai, phân bổ nguồn lực và quản lý rủi ro.
*   Các bên liên quan từ phía nghiệp vụ (Business Stakeholders, Compliance & Operations Officers) đối chiếu nghiệp vụ và kiểm tra tính tuân thủ pháp lý trước khi đưa hệ thống vào vận hành chính thức.

### 1.2 Scope (Phạm vi)
Dự án tập trung xây dựng hệ thống Onboarding tự động 100% tích hợp trên ứng dụng di động Mobile Banking (Android/iOS) của ABC Bank, cho phép khách hàng cá nhân đăng ký thông tin và sở hữu tài khoản ngân hàng từ xa thông qua công nghệ eKYC.

*   **Các phân hệ nằm trong phạm vi (In-Scope):**
    1.  **Phân hệ Đăng ký tài khoản:** Nhập số điện thoại, gửi và xác thực OTP di động thông qua cổng SMS Brandname, kiểm tra trạng thái trùng lặp thông tin khách hàng trên cơ sở dữ liệu Core Banking.
    2.  **Phân hệ Upload & Đọc CCCD (OCR Engine & Document Check):** Chụp ảnh hai mặt Căn cước công dân (CCCD), tự động nhận diện và trích xuất dữ liệu chữ bằng công nghệ OCR; tích hợp hệ thống phát hiện giấy tờ giả mạo (Document Anti-Spoofing).
    3.  **Phân hệ Xác thực khuôn mặt (Liveness Check & Face Match):** Kích hoạt camera trước, kiểm tra thực thể sống để chống giả mạo khuôn mặt (Presentation Attack Detection - PAD) và so khớp ảnh chân dung từ CCCD với khuôn mặt quét thực tế.
    4.  **Phân hệ Phê duyệt và Kích hoạt tài khoản:** Tự động đối chiếu danh sách cấm vận/rửa tiền (AML/PEP Screening); chuyển luồng xử lý thủ công (Manual Review) trên Ops Backoffice Portal đối với các trường hợp thuộc "vùng xám" (Grey Zone); tự động tạo CIF, cấp số tài khoản và thông báo kết quả qua SMS/Email.

*   **Các phân hệ nằm ngoài phạm vi (Out-of-Scope):**
    *   Hệ thống mở tài khoản trực tiếp tại quầy giao dịch vật lý của ABC Bank.
    *   Xác thực khách hàng doanh nghiệp hoặc khách hàng là người nước ngoài (bắt buộc thực hiện tại quầy).
    *   Xác thực bằng các loại giấy tờ khác không phải là Căn cước công dân (ví dụ: Chứng minh nhân dân cũ 9/12 số, Hộ chiếu, Bằng lái xe).

### 1.3 Definitions & Acronyms (Định nghĩa & Thuật ngữ viết tắt)

| Thuật ngữ / Viết tắt | Định nghĩa đầy đủ | Mô tả chi tiết |
| :--- | :--- | :--- |
| **eKYC** | Electronic Know Your Customer | Phương thức định danh khách hàng bằng phương tiện điện tử trực tuyến, không cần gặp mặt trực tiếp. |
| **OCR** | Optical Character Recognition | Công nghệ nhận dạng ký tự quang học, chuyển đổi ảnh chụp văn bản thành dữ liệu văn bản dạng ký tự số để máy tính xử lý. |
| **Liveness Check** | Sinh trắc học thực thể sống | Kỹ thuật kiểm tra xác nhận người đang thực hiện quét khuôn mặt trước camera là thực thể sống đang thao tác trực tiếp, không phải ảnh chụp hoặc video ghi lại. |
| **Face Match** | Đối chiếu khuôn mặt | Thuật toán AI so sánh và tính toán tỷ lệ tương đồng (%) giữa ảnh chân dung trên CCCD và ảnh quét mặt trực tiếp của khách hàng. |
| **CIF** | Customer Information File | Tệp thông tin khách hàng - mã định danh duy nhất của mỗi khách hàng trên hệ thống ngân hàng ABC Bank. |
| **Core Banking** | Hệ thống Ngân hàng lõi | Hệ thống xử lý thông tin tài khoản, số dư, giao dịch tài chính cốt lõi của ngân hàng. |
| **OTP** | One-Time Password | Mật khẩu dùng một lần được tạo tự động và gửi qua SMS/Email, có hiệu lực trong khoảng thời gian ngắn để xác thực giao dịch. |
| **AML** | Anti-Money Laundering | Quy định phòng chống rửa tiền mà các tổ chức tài chính bắt buộc phải tuân thủ nghiêm ngặt. |
| **PEP** | Politically Exposed Persons | Danh sách những cá nhân có ảnh hưởng chính trị, thuộc nhóm đối tượng cần kiểm soát rủi ro cao theo quy định quốc tế và Việt Nam. |
| **BCA API (C06)** | Bộ Công An API | Cổng API kết nối trực tiếp với Cơ sở dữ liệu quốc gia về dân cư để xác thực thông tin thẻ căn cước công dân gắn chip. |
| **NFC** | Near-Field Communication | Công nghệ giao tiếp trường gần, cho phép đọc dữ liệu lưu trữ mã hóa trong chip của CCCD thông qua cảm biến của điện thoại thông minh. |
| **Ops Portal** | Operations Backoffice Portal | Cổng thông tin nội bộ dành cho nhân viên Vận hành/Kiểm soát viên của ngân hàng phê duyệt và xử lý hồ sơ. |
| **SLA** | Service Level Agreement | Thỏa thuận mức độ dịch vụ cam kết, ví dụ như thời gian xử lý giao dịch hoặc thời gian phản hồi của nhân viên vận hành. |
| **PII** | Personally Identifiable Information | Thông tin định danh cá nhân mang tính chất nhạy cảm cần được bảo vệ nghiêm ngặt (như số CCCD, ảnh sinh trắc học, thông tin liên lạc). |

---

## PHẦN 2: OVERALL DESCRIPTION (MÔ TẢ TỔNG QUAN)

### 2.1 Product Perspective (Bối cảnh sản phẩm)
Hệ thống Mở tài khoản trực tuyến eKYC hoạt động như một thành phần thuộc lớp cổng vào (Onboarding Gateway) trong hệ sinh thái Ngân hàng số của ABC Bank. Hệ thống này kết nối chặt chẽ giữa ứng dụng khách hàng (Mobile Banking App) và các dịch vụ nền tảng nghiệp vụ phía sau (Back-end Services) của ngân hàng thông qua kiến trúc hướng dịch vụ (Microservices) kết nối bằng RESTful API.

Mối quan hệ tương tác của hệ thống eKYC với các cấu phần nghiệp vụ khác được thể hiện như sau:

```
[Mobile App (Android/iOS)] <---> [eKYC API Gateway] <---> [eKYC Engine (OCR/Liveness/Face Match)]
                                        ^
                                        | (REST API / HTTPS)
                                        v
                            [Internal Systems Integrator]
                             /          |          \
                            v           v           v
                    [Core Banking]   [AML System]   [Ops Backoffice Portal]
```

Hệ thống kế thừa toàn bộ hạ tầng bảo mật mạng và cơ chế cân bằng tải của ABC Bank, hoạt động liên tục 24/7/365 và tự động chuyển đổi dự phòng (Failover) để đảm bảo không gián đoạn dịch vụ.

### 2.2 User Classes and Characteristics (Lớp người dùng và Đặc điểm)

Hệ thống phục vụ ba nhóm đối tượng người dùng chính với các đặc điểm và quyền hạn khác nhau:

1.  **Khách hàng cá nhân (End-Customer):**
    *   **Đặc điểm:** Công dân Việt Nam từ đủ 15 tuổi trở lên, có smartphone chạy hệ điều hành iOS hoặc Android và có kết nối internet ổn định. Trình độ công nghệ thông tin ở mức phổ thông.
    *   **Yêu cầu hệ thống:** Giao diện trực quan, rõ ràng, các bước thao tác tối giản. Yêu cầu phản hồi thời gian thực tức thì khi chụp ảnh/quét mặt.
2.  **Kiểm soát viên vận hành (Ops Officer / Compliance Officer):**
    *   **Đặc điểm:** Nhân viên phòng Vận hành hoặc phòng Tuân thủ của ABC Bank. Sử dụng máy tính làm việc văn phòng, đã được đào tạo chuyên sâu về nhận diện tài liệu thật/giả và nghiệp vụ phê duyệt hồ sơ eKYC.
    *   **Yêu cầu hệ thống:** Giao diện web trực quan, tải dữ liệu nhanh, hiển thị song song thông tin và hình ảnh chụp gốc để dễ so sánh bằng mắt thường; hệ thống cảnh báo cụ thể những điểm bất thường do AI phát hiện.
3.  **Quản trị viên hệ thống (System Administrator):**
    *   **Đặc điểm:** Kỹ sư vận hành hệ thống CNTT của ngân hàng.
    *   **Yêu cầu hệ thống:** Quản lý cấu hình tham số hệ thống (ngưỡng điểm Face Match, thời gian OTP, SLA cảnh báo), giám sát hiệu năng API, và truy xuất log lỗi chi tiết khi cần điều tra sự cố.

### 2.3 Constraints (Các ràng buộc)

1.  **Ràng buộc pháp lý (Regulatory Constraints):**
    *   Tuân thủ nghiêm ngặt **Thông tư số 16/2020/TT-NHNN** của Ngân hàng Nhà nước Việt Nam quy định về mở và sử dụng tài khoản thanh toán bằng phương thức điện tử.
    *   Tuân thủ **Nghị định số 13/2023/NĐ-CP** về bảo vệ dữ liệu cá nhân (PII). Nghiêm cấm lưu trữ hình ảnh sinh trắc học và ảnh chụp giấy tờ tùy thân của khách hàng trên bộ nhớ cache di động sau khi kết thúc phiên giao dịch eKYC.
2.  **Ràng buộc công nghệ & Phần cứng (Hardware & Tech Constraints):**
    *   **Về phía máy khách (Client):** Điện thoại thông minh phải có camera hoạt động tốt với độ phân giải tối thiểu 5 Megapixel trở lên. Hệ điều hành được hỗ trợ tối thiểu là iOS 14.0 hoặc Android 9.0.
    *   **Về kết nối mạng:** Thiết bị của khách hàng cần duy trì kết nối Internet liên tục với băng thông tối thiểu đạt 5 Mbps (3G/4G/5G hoặc Wi-Fi).
    *   **Ràng buộc hệ thống nội bộ:** Mọi tích hợp thông tin với hệ thống Core Banking phải thực hiện thông qua các kết nối nội bộ được mã hóa nghiêm ngặt, tuân thủ tiêu chuẩn an toàn PCI-DSS.

---

## PHẦN 3: SPECIFIC FUNCTIONAL REQUIREMENTS (YÊU CẦU CHỨC NĂNG CHI TIẾT)

### 3.1 Module Đăng ký tài khoản (Account Registration Module)

#### 3.1.1 Yêu cầu chi tiết
*   **SRS-FR-01.1: Nhập Số điện thoại**
    *   Hệ thống hiển thị ô nhập số điện thoại Việt Nam (10 chữ số).
    *   Áp dụng quy tắc kiểm tra định dạng (Regex Validation) số điện thoại theo các đầu số hợp lệ của các nhà mạng viễn thông tại Việt Nam (Viettel, VinaPhone, MobiFone, Vietnamobile, Wintel, v.v.).
*   **SRS-FR-01.2: Gửi OTP xác thực**
    *   Sau khi khách hàng nhấn "Tiếp tục", hệ thống gửi yêu cầu tạo mã OTP (6 chữ số ngẫu nhiên) và đẩy sang dịch vụ SMS Brandname "ABC BANK" để gửi đến số điện thoại đăng ký.
    *   Thời gian gửi tin nhắn SMS chứa OTP đến máy khách không quá 10 giây.
*   **SRS-FR-01.3: Xác thực mã OTP**
    *   Hệ thống cung cấp giao diện nhập mã OTP gồm 6 ô nhập tương ứng.
    *   Thời gian hiệu lực của mã OTP mặc định là 120 giây (có thể cấu hình thay đổi từ 60 - 300 giây qua bảng quản trị).
    *   Hiển thị đồng hồ đếm ngược (Countdown Timer) trực quan trên màn hình. Hết thời gian đếm ngược, nút "Gửi lại OTP" mới được kích hoạt.
*   **SRS-FR-01.4: Quy tắc giới hạn sai số OTP**
    *   Khách hàng chỉ được phép nhập sai mã OTP tối đa 3 lần liên tiếp trong một phiên giao dịch.
    *   Nếu nhập sai quá 3 lần, hệ thống lập tức hủy phiên đăng ký hiện tại và tạm thời khóa số điện thoại này trên hệ thống trong vòng 24 giờ.
*   **SRS-FR-01.5: Kiểm tra trùng lặp thông tin trên Core Banking**
    *   Hệ thống thực hiện truy vấn đồng thời số điện thoại đăng ký trên cơ sở dữ liệu khách hàng hiện tại của ABC Bank.
    *   Nếu phát hiện số điện thoại đã tồn tại mã CIF đang hoạt động, hệ thống sẽ ngắt luồng eKYC và chuyển hướng khách hàng sang màn hình thông báo: *"Số điện thoại này đã được đăng ký tài khoản. Vui lòng đăng nhập hoặc sử dụng chức năng Quên mật khẩu"*.

#### 3.1.2 Luồng xử lý chi tiết (Use Case & Flow)
*   Xem chi tiết tại [UC-01: Xác thực OTP qua Số điện thoại](file:///c:/Users/DELL/Downloads/IT212/Session12/IT212_Session12_Bai2/ekyc_business_analysis.md#L249-L259).

### 3.2 Module Upload & Đọc CCCD - OCR (Document Verification & OCR Module)

#### 3.2.1 Yêu cầu chi tiết
*   **SRS-FR-02.1: Giao diện chụp ảnh hướng dẫn (Overlay Grid)**
    *   Khi kích hoạt camera chụp CCCD, ứng dụng hiển thị khung lưới định vị hình chữ nhật có tỷ lệ tương đồng với thẻ CCCD chuẩn.
    *   Hiển thị dòng chữ hướng dẫn trực quan: *"Vui lòng đặt mặt trước/mặt sau thẻ CCCD nằm gọn trong khung hình, không bị lóa và mất góc"*.
*   **SRS-FR-02.2: Tự động đánh giá chất lượng ảnh chụp thời gian thực**
    *   Ứng dụng sử dụng thuật toán phân tích ảnh cục bộ (Local Image Processing) trước khi tải lên máy chủ để đánh giá độ rõ nét:
        *   **Độ sáng (Brightness):** Không được quá tối hoặc bị lóa bóng đèn/ánh nắng mặt trời trực tiếp trên ảnh.
        *   **Độ mờ (Blur Detection):** Ảnh không được rung, nhòe nét.
        *   **Tính toàn vẹn (Integrity Check):** Không bị mất 4 góc của thẻ.
    *   Nếu phát hiện ảnh lỗi, hệ thống hiển thị cảnh báo hướng dẫn cụ thể trên màn hình thiết bị và yêu cầu khách hàng chụp lại (không cho gửi ảnh lỗi lên máy chủ để giảm tải hạ tầng mạng và máy chủ).
*   **SRS-FR-02.3: Công nghệ phát hiện giấy tờ giả mạo (Document Anti-Spoofing)**
    *   Hệ thống eKYC Engine tự động phân tích cấu trúc vật lý của giấy tờ được chụp gửi lên máy chủ:
        *   Phát hiện ảnh chụp lại từ màn hình điện thoại khác, màn hình máy tính (moiré pattern check).
        *   Phát hiện giấy tờ photo màu hoặc photo đen trắng không có giá trị định danh.
        *   Phát hiện giấy tờ bị can thiệp cắt ghép ảnh chân dung, cạo xóa thay đổi ký tự số (physically tampered documents).
    *   Nếu phát hiện dấu hiệu giả mạo, hệ thống đánh dấu trạng thái "Fraud Alert", ghi nhận lý do chi tiết vào log hệ thống, hiển thị thông báo lỗi từ chối mở tài khoản trực tuyến và kết thúc phiên làm việc.
*   **SRS-FR-02.4: Trích xuất dữ liệu chữ bằng OCR**
    *   Hệ thống OCR Engine tự động quét và nhận dạng văn bản tiếng Việt có dấu từ ảnh chụp mặt trước và mặt sau của thẻ CCCD đạt chuẩn.
    *   Các trường dữ liệu bắt buộc trích xuất bao gồm:
        *   *Mặt trước:* Số CCCD, Họ tên đầy đủ, Ngày tháng năm sinh, Giới tính, Quốc tịch, Quê quán, Nơi thường trú, Thời hạn hết hạn của thẻ.
        *   *Mặt sau:* Đặc điểm nhân dạng, Ngày cấp thẻ, Nơi cấp thẻ (Cục trưởng Cục Cảnh sát quản lý hành chính về trật tự xã hội).
    *   Độ chính xác trung bình của OCR đối với ký tự chữ Việt đạt tối thiểu 98%.
*   **SRS-FR-02.5: Kiểm tra hiệu lực pháp lý của giấy tờ**
    *   Hệ thống tự động so khớp ngày hết hạn trích xuất từ CCCD với ngày hiện tại của máy chủ.
    *   Nếu giấy tờ đã quá hạn hoặc còn hạn dưới 30 ngày, hệ thống hiển thị cảnh báo lỗi yêu cầu khách hàng sử dụng giấy tờ mới và kết thúc luồng.
*   **SRS-FR-02.6: Rà soát thông tin trích xuất**
    *   Hệ thống hiển thị màn hình biểu mẫu điền sẵn thông tin trích xuất từ OCR để khách hàng kiểm tra lại.
    *   Cho phép khách hàng chỉnh sửa các trường thông tin không nhạy cảm (như địa chỉ liên hệ hiện tại, email cá nhân, nghề nghiệp). Không cho phép khách hàng chỉnh sửa các thông tin cốt lõi trích xuất từ CCCD như Họ tên, Số CCCD, Ngày sinh, Giới tính.

#### 3.2.2 Luồng xử lý chi tiết (Use Case & Flow)
*   Xem chi tiết tại [UC-02: Xác thực Giấy tờ tùy thân](file:///c:/Users/DELL/Downloads/IT212/Session12/IT212_Session12_Bai2/ekyc_business_analysis.md#L262-L271).

### 3.3 Module Xác thực khuôn mặt (Liveness Check & Face Match Module)

#### 3.3.1 Yêu cầu chi tiết
*   **SRS-FR-03.1: Giao diện định hình quét khuôn mặt**
    *   Ứng dụng kích hoạt camera trước của điện thoại, hiển thị khung định vị hình oval (khớp với tỷ lệ khuôn mặt).
    *   Hiển thị dòng chữ hướng dẫn: *"Vui lòng đưa khuôn mặt vào giữa khung hình oval, tháo kính mắt hoặc khẩu trang nếu có"*.
*   **SRS-FR-03.2: Kiểm tra thực thể sống (Liveness Check)**
    *   Hệ thống chạy thuật toán kiểm tra tính xác thực thực thể sống của người trước camera:
        *   **Cơ chế Active Liveness:** Yêu cầu khách hàng thực hiện ngẫu nhiên 2 trong 4 hành động sinh học (chớp mắt, quay đầu sang trái/phải, mỉm cười, gật đầu). Thứ tự và loại hành động phải được tạo ngẫu nhiên cho mỗi phiên đăng ký nhằm chống tấn công dùng video quay sẵn.
        *   **Cơ chế Passive Liveness:** Hệ thống chụp một chuỗi khung hình liên tiếp và phân tích cấu trúc 3D, độ sâu của da mặt, sự thay đổi ánh sáng tự nhiên trên da mặt để phát hiện mặt nạ silicon/3D hoặc ảnh in chất lượng cao.
    *   Nếu kết quả Liveness Check thất bại (hệ thống phát hiện dấu hiệu sử dụng ảnh chụp, video phát lại hoặc mặt nạ giả lập), lập tức ngắt luồng đăng ký, ghi log cảnh báo tấn công giả mạo khuôn mặt (Presentation Attack).
*   **SRS-FR-03.3: Đối chiếu khuôn mặt (Face Matching)**
    *   Hệ thống trích xuất đặc trưng sinh trắc học (Feature Vector) từ ảnh quét mặt trực tiếp (sau khi đạt Liveness Check) và ảnh chân dung in trên CCCD được trích xuất ở bước chụp tài liệu.
    *   Tiến hành so khớp hai đặc trưng sinh trắc học này và trả về điểm số tương đồng (Confidence Score) tính theo tỷ lệ phần trăm từ 0% đến 100%.
*   **SRS-FR-03.4: Quy tắc phân luồng phê duyệt theo điểm so khớp**
    *   Hệ thống tự động áp dụng quy tắc nghiệp vụ để phân loại xử lý kết quả đối chiếu:
        *   **Trường hợp 1 (Auto-Approve):** Điểm số Face Match >= 85%. Hệ thống xác nhận khuôn mặt trùng khớp hoàn toàn với CCCD. Khách hàng được chuyển tiếp đến bước bổ sung thông tin.
        *   **Trường hợp 2 (Manual Review):** Điểm số Face Match nằm trong khoảng từ 70% đến dưới 85% (Grey Zone). Hệ thống cho phép khách hàng hoàn tất đăng ký nhưng đánh dấu hồ sơ là *"Chờ duyệt thủ công"* để chuyển tiếp sang Ops Backoffice Portal.
        *   **Trường hợp 3 (Auto-Reject):** Điểm số Face Match dưới 70%. Hệ thống từ chối đăng ký trực tiếp và thông báo lỗi: *"Xác thực khuôn mặt không thành công. Vui lòng thử lại hoặc đến chi nhánh ABC Bank gần nhất để được hỗ trợ trực tiếp"*.

#### 3.3.2 Luồng xử lý chi tiết (Use Case & Flow)
*   Xem chi tiết tại [UC-03: Xác thực Sinh trắc học & Đối chiếu khuôn mặt](file:///c:/Users/DELL/Downloads/IT212/Session12/IT212_Session12_Bai2/ekyc_business_analysis.md#L275-L285).

### 3.4 Module Kích hoạt tài khoản (Account Activation Module)

#### 3.4.1 Yêu cầu chi tiết
*   **SRS-FR-04.1: Kiểm tra an ninh danh sách đen (AML & PEP Screening)**
    *   Hệ thống tự động tích hợp thời gian thực với cơ sở dữ liệu AML & PEP của ngân hàng.
    *   Thực hiện kiểm tra họ tên đầy đủ và ngày sinh của khách hàng.
    *   Nếu phát hiện khách hàng trùng khớp với danh sách đen (Blacklist) rửa tiền, tài trợ khủng bố hoặc danh sách PEP thuộc nhóm cấm giao dịch tự động, hệ thống từ chối mở tài khoản, lưu log an ninh và gửi thông báo từ chối cho khách hàng.
*   **SRS-FR-04.2: Tự động khởi tạo thông tin trên Core Banking**
    *   Đối với hồ sơ eKYC hợp lệ hoàn toàn (đã qua Auto-Approve hoặc đã được Ops duyệt thủ công ở bước sau):
        *   Hệ thống gọi API của Core Banking để khởi tạo tệp thông tin khách hàng (CIF - Customer Information File) duy nhất dựa trên số CCCD.
        *   Tạo số tài khoản thanh toán mặc định theo cấu trúc quy định của ABC Bank.
        *   Tạo tài khoản sử dụng dịch vụ Digital Banking gắn với số điện thoại đăng ký của khách hàng.
*   **SRS-FR-04.3: Áp dụng hạn mức giao dịch eKYC**
    *   Tài khoản được tạo lập tự động qua luồng eKYC được gán hạn mức mặc định theo đúng Thông tư 16/2020/TT-NHNN:
        *   **Hạn mức giao dịch ghi nợ tối đa (Debit Limit):** 100,000,000 VNĐ/tháng/khách hàng (Một trăm triệu đồng).
    *   Trường hợp khách hàng muốn nâng hạn mức giao dịch cao hơn:
        *   Thực hiện luồng xác thực bổ sung bằng cách đọc chip CCCD qua cảm biến NFC của điện thoại di động kết nối trực tiếp với Cơ sở dữ liệu của Bộ Công An (BCA API C06) để nâng hạn mức điện tử.
        *   Hoặc khách hàng mang CCCD gốc đến phòng giao dịch của ABC Bank để xác minh chữ ký mẫu và thông tin trực tiếp.
*   **SRS-FR-04.4: Quy trình duyệt thủ công trên Ops Backoffice Portal**
    *   Hệ thống Backoffice Portal cung cấp màn hình hàng đợi xử lý eKYC dành cho Kiểm soát viên nghiệp vụ.
    *   Hiển thị chi tiết hồ sơ eKYC bị đưa vào vùng Grey Zone:
        *   Ảnh chụp gốc mặt trước/mặt sau CCCD.
        *   Ảnh selfie quét mặt trực tiếp dạng tĩnh và video Liveness cắt ngắn.
        *   Dữ liệu chữ trích xuất từ OCR đối chiếu với thông tin do khách hàng bổ sung.
        *   Lý do chi tiết hệ thống chuyển luồng duyệt thủ công (ví dụ: *"Face Match Score đạt 78%"*).
    *   Cho phép Kiểm soát viên nhấn nút **Phê duyệt (Approve)** hoặc **Từ chối (Reject)** (bắt buộc chọn lý do từ chối chuẩn hóa từ danh mục).
    *   Thời gian xử lý cam kết (SLA) tối đa là 15 phút trong giờ hành chính. Nếu quá 15 phút hồ sơ chưa được xử lý, hệ thống tự động đẩy cảnh báo SLA cấp 1 tới trưởng bộ phận Vận hành.
*   **SRS-FR-04.5: Gửi thông báo thông tin tài khoản thành công**
    *   Ngay sau khi tài khoản được kích hoạt thành công trên Core Banking, hệ thống tự động:
        *   Gửi tin nhắn SMS thông báo mở tài khoản thành công, chứa Số tài khoản mới và liên kết tải ứng dụng cùng hướng dẫn kích hoạt mật khẩu đăng nhập lần đầu.
        *   Gửi Email xác nhận mở tài khoản đính kèm tệp PDF về Điều kiện và Điều khoản sử dụng tài khoản thanh toán của ABC Bank.

#### 3.4.2 Luồng xử lý chi tiết (Use Case & Flow)
*   Xem chi tiết tại [UC-04: Phê duyệt hồ sơ eKYC thủ công](file:///c:/Users/DELL/Downloads/IT212/Session12/IT212_Session12_Bai2/ekyc_business_analysis.md#L288-L297).

---

## PHẦN 4: NON-FUNCTIONAL REQUIREMENTS (YÊU CẦU PHI CHỨC NĂNG)

### 4.1 Security (An toàn bảo mật)

*   **SRS-NFR-SEC.1: Mã hóa dữ liệu truyền tải**
    *   Toàn bộ dữ liệu truyền tải trên môi trường mạng giữa thiết bị di động của khách hàng (Mobile App), hệ thống trung gian eKYC Gateway, máy chủ xử lý eKYC Engine và hệ thống Core Banking phải được mã hóa bằng giao thức HTTPS, sử dụng chứng chỉ mã hóa TLS tối thiểu phiên bản 1.3.
*   **SRS-NFR-SEC.2: Mã hóa lưu trữ dữ liệu nhạy cảm (PII)**
    *   Các thông tin định danh cá nhân nhạy cảm của khách hàng bao gồm: Số CCCD, Họ tên, Ngày sinh, Số điện thoại, Địa chỉ email, Ảnh chụp chân dung CCCD và Ảnh sinh trắc học khi lưu trữ trong cơ sở dữ liệu vật lý phải được mã hóa ở cấp độ cột (Column-level encryption) sử dụng thuật toán mã hóa đối xứng AES-256.
    *   Khóa mật mã (Encryption Keys) dùng để giải mã phải được quản lý tập trung và bảo vệ trong thiết bị bảo mật chuyên dụng HSM (Hardware Security Module) hoặc dịch vụ quản lý khóa an toàn KMS (Key Management Service) độc lập với máy chủ ứng dụng.
*   **SRS-NFR-SEC.3: Bảo vệ dữ liệu cá nhân (Tuân thủ Nghị định 13/2023/NĐ-CP)**
    *   Hệ thống tuyệt đối không lưu giữ hình ảnh sinh trắc học và ảnh chụp thẻ CCCD của khách hàng trong bộ nhớ cục bộ (Local Storage/Cache) hoặc thư viện ảnh của thiết bị di động sau khi hoàn tất phiên làm việc eKYC.
    *   Hệ thống eKYC Gateway phải tự động xóa bỏ các dữ liệu tệp ảnh tạm thời trên máy chủ ngay sau khi đã hoàn tất đồng bộ dữ liệu sang Core Banking hoặc lưu trữ an toàn tại hệ thống kho lưu trữ tệp (File Storage) của ngân hàng.
*   **SRS-NFR-SEC.4: Cơ chế tự bảo vệ của Ứng dụng di động (Mobile App Security)**
    *   Ứng dụng di động phải tích hợp bộ công cụ tự bảo vệ Runtime Application Self-Protection (RASP):
        *   Tự động phát hiện thiết bị di động đã bị can thiệp hệ thống (Root đối với Android hoặc Jailbreak đối với iOS).
        *   Tích hợp cơ chế chống gỡ lỗi ứng dụng (Anti-debugging) và chống dịch ngược mã nguồn (Anti-tampering).
        *   Phát hiện ứng dụng đang chạy trong môi trường giả lập (Emulator) hoặc có ứng dụng ghi hình màn hình bên thứ ba đang chạy ngầm.
    *   Nếu phát hiện bất kỳ dấu hiệu không an toàn nào nêu trên, ứng dụng phải lập tức khóa giao diện eKYC, hiển thị thông báo thiết bị không an toàn và tự động kết thúc phiên làm việc.

### 4.2 Performance (Hiệu năng hệ thống)

*   **SRS-NFR-PER.1: Thời gian phản hồi OCR**
    *   Thời gian xử lý trích xuất dữ liệu ký tự từ ảnh chụp CCCD của OCR Engine tính từ lúc máy chủ nhận đủ dữ liệu ảnh đến lúc trả kết quả về Mobile App trung bình phải dưới 2.0 giây cho một giao dịch, và tối đa không quá 3.0 giây trong điều kiện mạng di động thông thường (băng thông mạng ổn định >= 3 Mbps).
*   **SRS-NFR-PER.2: Thời gian xử lý xác thực sinh trắc học**
    *   Tổng thời gian xử lý kiểm tra thực thể sống (Liveness Check) kết hợp đối chiếu khuôn mặt (Face Matching) của eKYC Engine trung bình không quá 3.0 giây cho một giao dịch dưới điều kiện băng thông mạng chuẩn.
*   **SRS-NFR-PER.3: Khả năng chịu tải hệ thống (Throughput & Concurrency)**
    *   Kiến trúc máy chủ eKYC Gateway và Engine xử lý AI phải đáp ứng dung lượng chịu tải (Throughput) tối thiểu đạt **500 giao dịch đồng thời trên giây (TPS - Transactions Per Second)** trong các khung giờ cao điểm mà không xảy ra hiện tượng phản hồi chậm hoặc nghẽn hàng đợi kết nối API.
    *   Hệ thống phải tự động tăng quy mô tài nguyên máy chủ ảo (Auto-scaling) dựa trên mức độ sử dụng CPU và bộ nhớ RAM của cụm máy chủ (Cluster).
*   **SRS-NFR-PER.4: Tỷ lệ lỗi kỹ thuật hệ thống**
    *   Tỷ lệ bỏ cuộc của khách hàng do các nguyên nhân lỗi kỹ thuật của hệ thống (lỗi gián đoạn API kết nối, trễ phản hồi máy chủ quá thời gian timeout 30 giây, crash ứng dụng) phải được kiểm soát nghiêm ngặt ở mức dưới 2% trên tổng số lượng phiên đăng ký eKYC được khởi tạo.

### 4.3 Availability & Reliability (Độ sẵn sàng & Độ tin cậy)

*   **SRS-NFR-AV-01: Chỉ số sẵn sàng hoạt động (Uptime SLA)**
    *   Hệ thống eKYC phải đảm bảo hoạt động liên tục 24/7/365 với chỉ số sẵn sàng hệ thống đạt tối thiểu **99.9%** thời gian hoạt động trong năm.
    *   Tổng thời gian ngừng hoạt động ngoài ý muốn (Unplanned Downtime) cộng dồn trong một năm tài chính không được vượt quá 8.76 giờ. Mọi hoạt động bảo trì định kỳ có kế hoạch phải được thực hiện vào khung giờ thấp điểm (từ 01h00 đến 03h00 sáng ngày Chủ Nhật) và phải thông báo trước cho người dùng tối thiểu 3 ngày làm việc.
*   **SRS-NFR-AV-02: Phục hồi sau thảm họa (Disaster Recovery)**
    *   Hệ thống eKYC của ngân hàng phải triển khai vận hành theo kiến trúc đa trung tâm dữ liệu Active-Active (hoạt động song song đồng thời) tại 2 vị trí địa lý độc lập hoàn toàn (Trung tâm dữ liệu chính - DC và Trung tâm dữ liệu dự phòng - DR).
    *   Trong trường hợp một Trung tâm dữ liệu gặp sự cố vật lý nghiêm trọng (mất điện diện rộng, cháy nổ, đứt cáp truyền dẫn chính), hệ thống cân bằng tải mạng phải tự động chuyển hướng toàn bộ lưu lượng người dùng (Auto-failover) sang trung tâm dữ liệu còn lại trong thời gian RTO (Recovery Time Objective) dưới 5 phút.
    *   Cơ chế đồng bộ dữ liệu giao dịch thời gian thực (Real-time Replication) giữa hai trung tâm dữ liệu phải đảm bảo chỉ số mất mát dữ liệu RPO (Recovery Point Objective) bằng 0, bảo đảm không làm mất thông tin đăng ký của bất kỳ khách hàng nào đang thực hiện dở dang giao dịch.

---
**Tài liệu kết thúc.**  
*Người lập: Senior Business Analyst (FinTech / Digital Onboarding Team - ABC Bank)*  
*Ngày lập: 01/07/2026*
*Phiên bản tài liệu: 1.0 (IEEE Spec)*
