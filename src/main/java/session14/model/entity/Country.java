package session14.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "countries")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Country {
    @Id
    @Column(name = "country_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long countryId;
    @Column(name = "country_name",length = 50, nullable = false,unique = true)
    private String countryName;
    @Column(name = "language", nullable = false,length = 30)
    private String language;

    @OneToMany(mappedBy = "country", fetch = FetchType.EAGER)
    private List<City> cities;
}
