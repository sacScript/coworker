package entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "DriverLicenses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DriverLicense {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(nullable = false)
    private String licenseNumber;

    @Column (nullable = false)
    private String category;

    @Column(nullable = false)
    private LocalDate isuedAt;

    @OneToMany(mappedBy = "user")
    private LocalDate expiresAt;

    @OneToOne(optional = false)
    @JoinColumn(name = "user_id"   , referencedColumnName = "id")
    private User user;
}
