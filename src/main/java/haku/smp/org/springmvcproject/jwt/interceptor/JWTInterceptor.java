package haku.smp.org.springmvcproject.jwt.interceptor;

import haku.smp.org.springmvcproject.jwt.util.JWTUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@RequiredArgsConstructor
public class JWTInterceptor implements HandlerInterceptor {

    private final JWTUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        if (HttpMethod.OPTIONS.matches(request.getMethod())) {
            return true;
        }

        String authorizationHeader = request.getHeader("Authorization");

        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            setJsonErrorResponse(response, "토큰이 없거나 잘못된 형식입니다."); // 💡 여기서 아래 메서드를 부름!
            return false;
        }

        String token = authorizationHeader.substring(7);

        try {
            String email = jwtUtil.getEmailFromToken(token);
            request.setAttribute("userEmail", email);
            return true;

        } catch (Exception e) {
            setJsonErrorResponse(response, "유효하지 않거나 만료된 토큰입니다."); // 💡 여기서 아래 메서드를 부름!
            return false;
        }
    }

    // 💡 에러 메시지 뱉어내는 로직은 반드시 Interceptor 클래스 안에 있어야 합니다!
    private void setJsonErrorResponse(HttpServletResponse response, String message) throws Exception {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json; charset=UTF-8");
        String json = "{\"error\": \"UNAUTHORIZED\", \"message\": \"" + message + "\"}";

        response.getWriter().write(json);
        response.getWriter().flush(); // "머뭇거리지 말고 바로 쏴라!"
    }
}