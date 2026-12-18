package sn.ept.testjpa.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "city", catalog = "client")
public class City {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "city_id") private Integer id;
    @Column(name = "city", nullable = false, length = 50) private String city;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "country_id", nullable = false) private Country country;
    @Column(name = "last_update", insertable = false, updatable = false) private Instant lastUpdate;

    public Integer getId() { return id; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Country getCountry() { return country; }
    public void setCountry(Country country) { this.country = country; }
    public Instant getLastUpdate() { return lastUpdate; }
}
