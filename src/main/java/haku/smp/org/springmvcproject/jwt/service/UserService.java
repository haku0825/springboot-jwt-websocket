package haku.smp.org.springmvcproject.jwt.service;

import haku.smp.org.springmvcproject.jwt.entity.User;
import haku.smp.org.springmvcproject.jwt.entity.UserDTO;
import haku.smp.org.springmvcproject.jwt.repository.UserRepository;
import haku.smp.org.springmvcproject.jwt.util.JWTUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service // "스프링아, 이건 비즈니스 로직을 처리하는 서비스야!"
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository; // DB랑 통신하기 위해 리포지토리 소환
    private final JWTUtil jwtUtil;

    @Transactional // 💡 이 메서드 안의 작업은 하나의 '트랜잭션(작업 단위)'으로 묶입니다. (실패 시 롤백)
    public void signup(UserDTO requestDto) {

        // 1. 이메일 중복 체크 (UserRepository에 만들어둔 메서드 사용!)
        if (userRepository.existsByEmail(requestDto.getEmail())) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }

        // 2. DTO(상자)에 들어있는 데이터를 꺼내서 User 엔티티(DB용 객체)로 변환
        User user = User.builder()
                .email(requestDto.getEmail())
                .password(requestDto.getPassword()) // 🚨 주의: 현재는 비밀번호를 날것 그대로 저장합니다!
                .role("ROLE_USER")
                .build();

        // 3. DB에 저장
        System.out.println("회원가입 성공");
        userRepository.save(user);
    }

    public String login(UserDTO requestDto) {
        // 1. 이메일로 유저 찾기
        User user = userRepository.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("가입되지 않은 이메일입니다."));

        // 2. 비밀번호 일치 확인 (지금은 날것 그대로 비교)
        if (!user.getPassword().equals(requestDto.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        // 3. 비밀번호가 맞다면 JwtUtil을 써서 토큰 생성 후 반환!
        System.out.println("로그인 성공");
        return jwtUtil.createToken(user.getEmail());
    }
}