package entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;
@Entity
@Table(name = "Vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(nullable = false)
    private String plate;

    @Column (nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private Integer year;

    @Column(nullable = false)
    private String status;

    @OneToMany (mappedBy = "vehicle")
    private Set<Reservation> reservations;

    @JoinColumn(name = "station_id")
    private Station stations;
}
