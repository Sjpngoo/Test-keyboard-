# Việt Voice Float
Ứng dụng Android tối giản có nút micro nổi, kéo thả được và nhận dạng giọng nói tiếng Việt (`vi-VN`).

## Build APK bằng GitHub Actions
1. Giải nén ZIP này.
2. Mở repository GitHub của bạn và chọn **Add file → Upload files**.
3. Tải lên **toàn bộ nội dung bên trong thư mục VietVoiceFloat** (không tải nguyên thư mục lồng bên trong).
4. Commit lên nhánh `main`.
5. Mở tab **Actions** → workflow **Android Debug APK** → tải artifact `VietVoiceFloat-debug-apk`.

## Cài đặt
Mở app, cấp quyền hiển thị trên ứng dụng khác, quyền micro và bật dịch vụ Trợ năng Việt Voice Float. Sau đó bật nút micro nổi, mở ô nhập văn bản ở ứng dụng khác và chạm micro để nói.

Lưu ý: khả năng nhận dạng phụ thuộc dịch vụ Speech Recognition có trên điện thoại. Một số ứng dụng chặn Accessibility hoặc không hỗ trợ thao tác đặt văn bản. Bản đầu dùng `ACTION_SET_TEXT`, nên có thể thay nội dung ô nhập thay vì nối tại con trỏ.
