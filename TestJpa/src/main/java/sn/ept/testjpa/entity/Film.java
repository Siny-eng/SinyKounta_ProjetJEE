package sn.ept.testjpa.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "film", catalog = "stock")
public class Film {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "film_id") private Integer id;
    @Column(name = "title", nullable = false, length = 128) private String title;
    @Lob @Column(name = "description") private String description;
    @Column(name = "release_year") private Integer releaseYear;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "language_id", nullable = false) private Language language;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "original_language_id") private Language originalLanguage;
    @Column(name = "rental_duration", nullable = false) private Short rentalDuration = 3;
    @Column(name = "rental_rate", nullable = false, precision = 4, scale = 2) private BigDecimal rentalRate = new BigDecimal("4.99");
    @Column(name = "length") private Integer length;
    @Column(name = "replacement_cost", nullable = false, precision = 5, scale = 2) private BigDecimal replacementCost = new BigDecimal("19.99");
    @Column(name = "rating", length = 5) private String rating;
    @Column(name = "special_features") private String specialFeatures;
    @Column(name = "last_update", insertable = false, updatable = false) private Instant lastUpdate;

    @ManyToMany
    @JoinTable(name = "film_actor", catalog = "stock",
        joinColumns = @JoinColumn(name = "film_id"), inverseJoinColumns = @JoinColumn(name = "actor_id"))
    private Set<Actor> actors = new LinkedHashSet<>();
    @ManyToMany
    @JoinTable(name = "film_category", catalog = "stock",
        joinColumns = @JoinColumn(name = "film_id"), inverseJoinColumns = @JoinColumn(name = "category_id"))
    private Set<Category> categories = new LinkedHashSet<>();

    public Integer getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }
    public Language getLanguage() { return language; }
    public void setLanguage(Language l) { this.language = l; }
    public Set<Actor> getActors() { return actors; }
    public Set<Category> getCategories() { return categories; }
}
