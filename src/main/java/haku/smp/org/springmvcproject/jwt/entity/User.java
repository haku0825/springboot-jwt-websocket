package haku.smp.org.springmvcproject.jwt.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users") // 보통 DB에서 user는 예약어라 users로 씁니다
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // JWT 권한 제어를 위해 필요 (예: ROLE_USER)

    @Builder
    public User(String email, String password, String role) {
        this.email = email;
        this.password = password;
        this.role = role != null ? role : "ROLE_USER";
    }
}
