package entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;
@Entity
@Table(name = "Stations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Station {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column (nullable = false)
    private String city;

    @Column(nullable = false)
    private String address;

    @OneToMany(mappedBy = "station")
    private Set<Vehicle> vehicles;
}
