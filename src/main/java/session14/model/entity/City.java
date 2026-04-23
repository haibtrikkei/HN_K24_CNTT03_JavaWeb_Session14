package session14.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cities")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "city_id")
    private Long cityId;
    @Column(name = "city_name", length = 100, nullable = false,unique = true)
    private String cityName;
    private Double area;
    private Long population;

    @ManyToOne
    @JoinColumn(name = "country_id",referencedColumnName = "country_id")
    private Country country;
}
