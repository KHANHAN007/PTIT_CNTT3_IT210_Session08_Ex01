Phần 1 – Phân tích (ngắn gọn)

    Lỗi 1: Dùng @NotNull chỉ kiểm tra null, không chặn chuỗi rỗng hoặc toàn khoảng trắng → dữ liệu "   " vẫn được lưu.


    Lỗi 2: Thiếu @Valid trong Controller → validation không chạy → request từ Postman không bị chặn, có thể gây lỗi 500.


Kết luận: Sai annotation (@NotNull) và thiếu @Valid khiến validation không hiệu quả.