package haku.smp.org.springmvcproject.jwt.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JWTUtil {

    // 💡 아주 중요한 비밀키! (실제로는 application.yml에 숨겨둬야 하지만, 지금은 테스트용으로 직접 씁니다)
    // 최소 32바이트(256비트) 이상의 길고 복잡한 문자열이어야 합니다.
    private static final String SECRET_STRING = "my-super-secret-key-for-jwt-test-please-make-it-long";

    // 문자열 비밀키를 암호화 알고리즘에 맞는 SecretKey 객체로 변환
    private final SecretKey secretKey = Keys.hmacShaKeyFor(SECRET_STRING.getBytes(StandardCharsets.UTF_8));
    // 토큰 유효시간 (예: 1시간 = 1000ms * 60 * 60)
    private final long expTime = 1000 * 60 * 60;

    /**
     * 1. JWT 토큰 생성 메서드 (로그인 성공 시 호출)
     */
    public String createToken(String email) {
        return Jwts.builder()
                .subject(email) // 토큰의 주인 (이메일)
                .issuedAt(new Date()) // 토큰 발행 시간
                .expiration(new Date(System.currentTimeMillis() + expTime)) // 토큰 만료 시간
                .signWith(secretKey) // 내 비밀키로 도장 쾅! (위조 방지)
                .compact(); // 문자열로 압축
    }

    /**
     * 2. 토큰에서 이메일 꺼내기 (인터셉터에서 검사할 때 사용)
     */
    public String getEmailFromToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey) // "내 비밀키로 찍은 도장이 맞나?" 확인
                .build()
                .parseSignedClaims(token) // 토큰을 열어서
                .getPayload()
                .getSubject(); // 아까 넣었던 이메일을 꺼냄
    }
}
