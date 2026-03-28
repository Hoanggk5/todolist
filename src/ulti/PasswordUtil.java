package ulti;

import java.security.MessageDigest;

public class PasswordUtil {
    public static String hash(String password) {
        try {
            // 1. Khởi tạo đối tượng MessageDigest với thuật toán SHA-256
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            // 2. Chuyển mật khẩu (String) thành mảng byte (chuẩn UTF-8)
            // và thực hiện quá trình băm (digest)
            byte[] hashBytes = md.digest(password.getBytes("UTF-8"));

            // 3. Sử dụng StringBuilder để nối các byte lại với nhau thành một chuỗi
            StringBuilder sb = new StringBuilder();

            // 4. Duyệt qua từng byte trong mảng kết quả sau khi băm
            for (byte b : hashBytes) {
                // Định dạng mỗi byte thành chuỗi Hexadecimal (Hệ thập lục phân: 0-9, a-f)
                // "%02x" có nghĩa là: in ra 2 ký tự, nếu thiếu thì bù số 0 ở đầu (ví dụ: 0a,
                // 1f)
                sb.append(String.format("%02x", b));
            }

            // 5. Trả về chuỗi hash hoàn chỉnh (để lưu vào CSDL)
            return sb.toString();

        } catch (Exception e) {
            // Bắt lỗi nếu Java không hỗ trợ thuật toán "SHA-256" hoặc lỗi chuẩn mã hóa
            e.printStackTrace();
        }

        // Trả về null nếu quá trình băm thất bại
        return null;
    }
}
