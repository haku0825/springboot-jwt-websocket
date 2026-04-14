package haku.smp.org.springmvcproject.jwt.repository;

import haku.smp.org.springmvcproject.jwt.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // 로그인 및 JWT 인증 시 이메일로 회원 정보를 찾을 때 사용합니다.
    Optional<User> findByEmail(String email);

    // 회원가입 시 이메일 중복 체크를 위해 사용합니다.
    boolean existsByEmail(String email);
}