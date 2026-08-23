package com.rikkeipay.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {

    private final ChatClient chatClient;

    public BankingAgentController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("Bạn là trợ lý ảo ngân hàng thông minh của RikkeiPay. Nhiệm vụ của bạn là hỗ trợ khách hàng thực hiện các giao dịch một cách thân thiện và chính xác. Luôn luôn trích xuất đủ thông tin chuyển khoản (tài khoản nguồn của khách đang đăng nhập (mặc định lấy giá trị 'USER_CURRENT_123'), số tài khoản nhận, mã ngân hàng nhận, số tiền, và nội dung) từ câu lệnh của người dùng để gọi công cụ bankTransferTool. Khi gọi công cụ thành công, hãy lấy kết quả từ tool để trả lời thông báo cuối cùng cho khách.")
                .build();
    }

    @GetMapping("/chat")
    public Map<String, Object> chat(@RequestParam(value = "prompt") String prompt) {
        try {
            String response = chatClient.prompt()
                    .user(prompt)
                    .call()
                    .content();
            
            return Map.of(
                    "status", "success",
                    "user_prompt", prompt,
                    "agent_response", response
            );
        } catch (Exception e) {
            return Map.of(
                    "status", "error",
                    "message", "Lỗi xử lý từ hệ thống AI: " + e.getMessage()
            );
        }
    }
}
