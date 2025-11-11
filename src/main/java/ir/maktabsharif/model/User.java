package ir.maktabsharif.model;

import ir.maktabsharif.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "users")
public class User extends BaseModel<Long> {

    private String username;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;

}
