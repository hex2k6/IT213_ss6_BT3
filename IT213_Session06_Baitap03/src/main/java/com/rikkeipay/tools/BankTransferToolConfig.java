package com.rikkeipay.tools;

import com.rikkeipay.dto.TransferRequest;
import com.rikkeipay.dto.TransferResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Function;

@Configuration
public class BankTransferToolConfig {

    // Giả lập số dư cố định trong Core Banking
    private static final BigDecimal FIXED_BALANCE = new BigDecimal("10000000.0"); // 10,000,000 VND

    @Bean
    @Description("Thực hiện giao dịch chuyển khoản ngân hàng. Hàm này nhận vào thông tin chuyển khoản (tài khoản gửi, tài khoản nhận, mã ngân hàng, số tiền, nội dung) và xử lý trừ tiền trên hệ thống Core Banking.")
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> {
            System.out.println(">>> [Core Banking] Processing transfer request: " + request);
            
            // Giả lập kiểm tra số dư
            if (request.amount().compareTo(FIXED_BALANCE) > 0) {
                System.out.println(">>> [Core Banking] Transfer FAILED: Insufficient balance.");
                return new TransferResponse(
                        null, 
                        "FAILED", 
                        "Số dư tài khoản không đủ để thực hiện giao dịch."
                );
            }

            // Giả lập thực hiện thành công
            String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            System.out.println(">>> [Core Banking] Transfer SUCCESS. Transaction ID: " + transactionId);
            
            return new TransferResponse(
                    transactionId,
                    "SUCCESS",
                    "Giao dịch chuyển khoản thành công."
            );
        };
    }
}
