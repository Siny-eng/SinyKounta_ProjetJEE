package sn.ept.testjpa.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "actor", catalog = "stock")
public class Actor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "actor_id") private Integer id;
    @Column(name = "first_name", nullable = false, length = 45) private String firstName;
    @Column(name = "last_name", nullable = false, length = 45) private String lastName;
    @Column(name = "last_update", insertable = false, updatable = false) private Instant lastUpdate;
    @ManyToMany(mappedBy = "actors") private Set<Film> films = new LinkedHashSet<>();

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String v) { this.firstName = v; }
    public String getLastName() { return lastName; }
    public void setLastName(String v) { this.lastName = v; }
    public Instant getLastUpdate() { return lastUpdate; }
    public Set<Film> getFilms() { return films; }
}
