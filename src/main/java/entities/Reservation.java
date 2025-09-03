package entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;
@Entity
@Table(name = "Reservations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(nullable = false)
    private java.time.OffsetDateTime pickupAt;

    @Column (nullable = false)
    private OffsetDateTime returnAt;

    @Column(nullable = false)
    private BigDecimal totalPrice;

    @Column(nullable = false)
    private String status;

    @JoinColumn(name = "user_id" , referencedColumnName = "id")
    private User users;

    @JoinColumn(name = "vehicle_id" , referencedColumnName = "id")
    private Vehicle vehicles;
}
