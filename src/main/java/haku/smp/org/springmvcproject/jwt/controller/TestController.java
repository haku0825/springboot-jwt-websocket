package haku.smp.org.springmvcproject.jwt.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    // 클라이언트가 넘겨줄 JSON 데이터를 받을 빈 상자(DTO)
    @Getter
    public static class MessageDto {
        private String text;
    }

    @PostMapping("/message")
    public ResponseEntity<String> printMessage(@RequestBody MessageDto messageDto, HttpServletRequest request) {

        // 문지기가 주머니에 넣어준 이메일 꺼내기
        String userEmail = (String) request.getAttribute("userEmail");

        // 사용자가 보낸 텍스트 꺼내기
        String userInput = messageDto.getText();

        // 💡 서버 콘솔 창에 출력!
        System.out.println("====================================");
        System.out.println("요청한 유저: " + userEmail);
        System.out.println("유저가 입력한 텍스트: " + userInput);
        System.out.println("====================================");

        return ResponseEntity.ok("서버 콘솔 창을 확인해보세요!");
    }
}