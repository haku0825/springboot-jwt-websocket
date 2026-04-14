package haku.smp.org.springmvcproject.jwt.controller;

import haku.smp.org.springmvcproject.jwt.entity.UserDTO;
import haku.smp.org.springmvcproject.jwt.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // JSON 형태로 데이터를 주고받는 API 컨트롤러라는 뜻
@RequestMapping("/api/users") // 이 컨트롤러의 기본 주소 설정
@RequiredArgsConstructor
public class UserController {

    private final UserService userService; // 서비스 소환

    // POST 방식으로 들어오는 /api/users/signup 요청을 처리
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody UserDTO requestDto) {

        // 1. 안내 데스크는 사용자가 준 데이터를 그대로 서비스(실무자)에게 넘깁니다.
        userService.signup(requestDto);

        // 2. 서비스가 에러 없이 일을 마치면 사용자에게 "성공" 메시지를 보냅니다.
        return ResponseEntity.ok("회원가입이 성공적으로 완료되었습니다.");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserDTO requestDto, HttpServletResponse response) {
        String token = userService.login(requestDto);

        // 💡 쿠키 생성
        Cookie cookie = new Cookie("Authorization", token); // 이름은 자유롭게 (예: Authorization)
        cookie.setHttpOnly(true);   // 자바스크립트 접근 차단 (보안 핵심!)
        cookie.setSecure(false);    // true로 설정하면 HTTPS에서만 작동 (로컬 테스트는 false)
        cookie.setPath("/");        // 모든 경로에서 쿠키 사용 가능
        cookie.setMaxAge(60 * 60);  // 쿠키 유효 시간 (1시간)

        // 응답 헤더에 쿠키 추가
        response.addCookie(cookie);

        return ResponseEntity.ok("로그인 성공! 쿠키가 발급되었습니다.");
    }
}