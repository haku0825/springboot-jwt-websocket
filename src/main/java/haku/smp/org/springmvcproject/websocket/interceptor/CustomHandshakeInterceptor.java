package haku.smp.org.springmvcproject.websocket.interceptor;

import haku.smp.org.springmvcproject.jwt.util.JWTUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class CustomHandshakeInterceptor implements HandshakeInterceptor {

    private final JWTUtil jwtUtil;

    @Override
    public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response, WebSocketHandler wsHandler, Map<String, Object> attributes) throws Exception {

        if (request instanceof ServletServerHttpRequest servletRequest) {
            HttpServletRequest req = servletRequest.getServletRequest();

            // 1. 브라우저가 가져온 쿠키 뭉치를 꺼냅니다.
            Cookie[] cookies = req.getCookies();
            String token = null;

            // 2. 그중에서 우리가 로그인할 때 구워준 "Authorization" 쿠키만 찾습니다.
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if ("Authorization".equals(cookie.getName())) { // 💡 쿠키 이름 확인!
                        token = cookie.getValue();
                        break;
                    }
                }
            }

            // 3. 쿠키가 없거나, 토큰이 썩었으면 가차 없이 입구 컷! (터널 생성 거절)
            if (token == null) {
                System.out.println("🚨 [웹소켓 차단] 쿠키가 없습니다!");
                return false;
            }

            try {
                // 4. 토큰이 진짜인지 확인하고, 이메일을 꺼냅니다.
                String email = jwtUtil.getEmailFromToken(token);

                // 5. 나중에 채팅 컨트롤러에서 "누가 보낸 메시지인지" 알 수 있게 주머니에 담아둡니다.
                attributes.put("userEmail", email);
                System.out.println("✅ [웹소켓 개통] 환영합니다, " + email + "님!");
                return true; // 터널 뚫기 허락!

            } catch (Exception e) {
                System.out.println("🚨 [웹소켓 차단] 토큰이 거절당한 이유: " + e.getMessage());
                return false;
            }
        }
        return false;
    }

    @Override
    public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response, WebSocketHandler wsHandler, Exception exception) {
        // 통과 후엔 딱히 할 일 없음!
    }
}