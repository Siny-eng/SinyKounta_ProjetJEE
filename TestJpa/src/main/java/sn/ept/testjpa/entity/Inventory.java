package sn.ept.testjpa.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "inventory", catalog = "stock")
public class Inventory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "inventory_id") private Integer id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id", nullable = false) private Film film;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false) private Store store;
    @Column(name = "last_update", insertable = false, updatable = false) private Instant lastUpdate;

    public Integer getId() { return id; }
    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
    public Instant getLastUpdate() { return lastUpdate; }
}
