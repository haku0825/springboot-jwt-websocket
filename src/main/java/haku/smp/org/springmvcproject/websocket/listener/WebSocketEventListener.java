package haku.smp.org.springmvcproject.websocket.listener;

import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent; // 💡 이거 추가!
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class WebSocketEventListener {

    // 🌟 1. 진짜배기 100% STOMP 연결 성공 감지기!
    @EventListener
    public void handleWebSocketConnectListener(SessionConnectedEvent event) {
        // 이 메서드는 터널만 뚫렸을 때는 안 실행됩니다.
        // 터널 뚫기 -> CONNECT 편지 전송 -> 서버가 CONNECTED 답장 줌 -> 💡이때 실행됨!
        System.out.println("🎉 [STOMP 우체국 입장 완료] 프론트엔드와 완벽하게 연결되었습니다!");
        System.out.println(event);
    }

    // ❌ 2. 아까 만든 연결 종료 감지기
    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());

        String userEmail = (String) headerAccessor.getSessionAttributes().get("userEmail");

        if (userEmail != null) {
            System.out.println("❌ [웹소켓 종료] " + userEmail + " 님이 연결을 끊고 나갔습니다. (터널 폐쇄)");
        } else {
            System.out.println("❌ [웹소켓 종료] 누군가 연결을 끊었습니다.");
        }
    }
}