package ir.maktabsharif.model;

import jakarta.persistence.Entity;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Transient;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Ticket extends BaseModel<Long> {

    private String companyName;
    private String departure;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime destinationTime;
    private double price;
    private int quantity;
    @Transient
    private String route;

    @PreUpdate
    private void preUpdate(){
        this.route = this.departure+"->"+this.destination;
    }


}
