package ra;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.math.BigDecimal;
import java.util.Set;

public class ValidationTestRunner {
    public static void main(String[] args) {
        // Khởi tạo Validator
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();

            System.out.println("=== KIỂM THỬ 1: Gửi Request KHÔNG HỢP LỆ (Số tiền < 10,000 và sai mã ngân hàng) ===");
            TransferRequestDto.TransferRequest invalidRequest = new TransferRequestDto.TransferRequest(
                    1001L,
                    "123456789",
                    "INVALID_BANK", // Mã ngân hàng không nằm trong danh sách hợp lệ
                    new BigDecimal("5000.00"), // Nhỏ hơn 10,000 VND
                    "Chuyển tiền ăn trưa"
            );

            Set<ConstraintViolation<TransferRequestDto.TransferRequest>> violations = validator.validate(invalidRequest);

            if (!violations.isEmpty()) {
                System.out.println(" CƠ CHẾ VALIDATION ĐÃ CHẶN ĐỨNG REQUEST LỖI:");
                for (ConstraintViolation<TransferRequestDto.TransferRequest> violation : violations) {
                    System.out.println(" - Trường [" + violation.getPropertyPath() + "]: " + violation.getMessage());
                }
            } else {
                System.out.println(" Request hợp lệ.");
            }

            System.out.println("\n=== KIỂM THỬ 2: Gửi Request HỢP LỆ ===");
            TransferRequestDto.TransferRequest validRequest = new TransferRequestDto.TransferRequest(
                    1001L,
                    "9876543210",
                    "VCB",
                    new BigDecimal("50000.00"), // Hợp lệ (>= 10,000)
                    "Thanh toán tiền học"
            );

            Set<ConstraintViolation<TransferRequestDto.TransferRequest>> validViolations = validator.validate(validRequest);
            if (validViolations.isEmpty()) {
                System.out.println(" Request hợp lệ thành công! Dữ liệu sẵn sàng gửi tới Core Banking.");
            } else {
                for (ConstraintViolation<TransferRequestDto.TransferRequest> violation : validViolations) {
                    System.out.println(" - Lỗi: " + violation.getMessage());
                }
            }
        }
    }
}