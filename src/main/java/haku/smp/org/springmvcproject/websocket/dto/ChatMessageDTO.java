package haku.smp.org.springmvcproject.websocket.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChatMessageDTO {
    private String roomId;
    private String sender;
    private String message;
}