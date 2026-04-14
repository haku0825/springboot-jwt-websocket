package haku.smp.org.springmvcproject.websocket.controller;

import haku.smp.org.springmvcproject.websocket.dto.ChatMessageDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    // 💡 스프링이 제공하는 강력한 확성기(방송국) 객체입니다.
    private final SimpMessagingTemplate messagingTemplate;

    // 프론트가 /pub/chat/message 로 편지를 보내면 이 메서드가 낚아챕니다!
    // (설정에서 /pub 을 프리픽스로 잡았기 때문에 여기선 /chat/message 만 씁니다)
    @MessageMapping("/chat/message")
    public void sendMessage(ChatMessageDTO message, SimpMessageHeaderAccessor accessor) {

        // 🚨 1. 해커 방어: 프론트가 보낸 가짜 발신자는 버리고, 문지기가 검증한 진짜 이메일을 꺼냅니다.
        String realSenderEmail = (String) accessor.getSessionAttributes().get("userEmail");
        message.setSender(realSenderEmail);

        // 2. 로그로 확인
        System.out.println("💌 [메시지 수신] " + realSenderEmail + " -> " + message.getRoomId() + "번 방: " + message.getMessage());

        // 3. 확성기로 쏘기! (/sub/chat/room/{방번호} 를 구독 중인 모두에게 DTO를 JSON으로 날림)
        messagingTemplate.convertAndSend("/sub/chat/room/" + message.getRoomId(), message);
    }
}