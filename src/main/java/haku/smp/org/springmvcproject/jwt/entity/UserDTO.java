package haku.smp.org.springmvcproject.jwt.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UserDTO {

    private String email;
    private String password;

    // 💡 생성자는 보통 JSON 데이터를 스프링이 알아서 넣어주기 때문에
    // @NoArgsConstructor와 @Getter만 있으면 충분합니다.
}