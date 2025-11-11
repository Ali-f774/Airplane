package ir.maktabsharif.model;

import jakarta.persistence.Entity;
import lombok.*;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class City extends BaseModel<Long> {
    @NonNull
    private String name;
}
