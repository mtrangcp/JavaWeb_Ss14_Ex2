Vì sao vẫn bị CANCELLED dù “Hoàn kho” lỗi?
Do  không dùng Transaction, nên hệ thống chạy kiểu:
mỗi thao tác = 1 lần commit ngầm (auto-commit)

Exception xảy ra
→ nhưng không có rollback
Hậu quả
Đơn hàng:  đã CANCELLED
Kho:  chưa hoàn lại stock

--> Hệ thống bị lệch dữ liệu:

Kho bị thiếu hàng (mất inventory)
Báo cáo sai
Có thể bán thiếu hàng thật
