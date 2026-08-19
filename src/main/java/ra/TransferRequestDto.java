package ra;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class TransferRequestDto {

    /**
     * Định nghĩa Java Record TransferRequest đại diện cho yêu cầu chuyển khoản
     */
    public record TransferRequest(
            @NotNull(message = "ID tài khoản nguồn không được để trống")
            Long senderAccountId,

            @NotBlank(message = "Số tài khoản nhận không được để trống")
            @Pattern(regexp = "^\\d{8,15}$", message = "Số tài khoản nhận phải từ 8 đến 15 chữ số")
            String receiverAccountNumber,

            @NotBlank(message = "Mã ngân hàng nhận không được để trống")
            @Pattern(regexp = "^(VCB|TCB|MB|ACB|BIDV|CTG)$", message = "Mã ngân hàng nhận phải thuộc danh sách hợp lệ (VCB, TCB, MB, ACB, BIDV, CTG)")
            String bankCode,

            @NotNull(message = "Số tiền chuyển không được để trống")
            @DecimalMin(value = "10000.00", inclusive = true, message = "Số tiền chuyển khoản tối thiểu phải từ 10,000 VND trở lên")
            BigDecimal amount,

            @Size(max = 255, message = "Nội dung chuyển khoản không được vượt quá 255 ký tự")
            String description
    ) {}

    /**
     * Định nghĩa Java Record TransferResponse đại diện cho kết quả giao dịch từ Core Banking
     */
    public record TransferResponse(
            String transactionId,
            String status, // SUCCESS hoặc FAILED
            String message
    ) {}
}
