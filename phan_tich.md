# Phần 1 – Phân tích logic
Đoạn code InsecureTokenService có hai lỗ hổng chính:
HARDCODED_SECRET_KEY
Khóa bí mật JWT được viết trực tiếp trong mã nguồn.
Hậu quả:
Nếu mã nguồn bị rò rỉ (qua GitHub, reverse-engineering, hoặc truy cập trái phép), 
kẻ tấn công sẽ có toàn quyền tạo token giả mạo.
Với secret key, attacker có thể sinh ra Access Token mang quyền admin,
khiến hệ thống không phân biệt được token thật và giả.
ACCESS_TOKEN_EXPIRATION_DAYS = 30
Thời gian sống của Access Token quá dài (30 ngày).
Hậu quả:
Nếu token bị đánh cắp, attacker có thể dùng liên tục trong 30 ngày.
Tăng nguy cơ bị khai thác lâu dài, khó phát hiện.
Trong môi trường giao dịch chứng khoán, điều này cực kỳ nguy hiểm vì attacker có thể thực hiện nhiều lệnh gian lận.
Kịch bản tấn công:
Attacker lấy được secret key → tạo token giả mạo với quyền admin 
-> truy cập hệ thống, thay đổi dữ liệu, thực hiện giao dịch bất hợp pháp.
Token bị đánh cắp (qua MITM, XSS, hoặc log rò rỉ) → attacker dùng token đó trong suốt 30 ngày để thao túng giao dịch.