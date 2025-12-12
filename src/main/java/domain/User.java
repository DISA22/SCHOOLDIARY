package domain;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User implements Cloneable {
    private UUID id;

    private String login;

    private String passwordHash;

    private String fio;

    private Role role;

    private LocalDateTime createdAt;

    private LocalDateTime modifiedAt;


    @Override
    public User clone() {
        try {
            return (User) super.clone();
        } catch (CloneNotSupportedException e) {
            System.out.println("Не смогли склонировать");
            throw new RuntimeException(e);
        }
    }
}
