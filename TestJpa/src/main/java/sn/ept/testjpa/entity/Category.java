package sn.ept.testjpa.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "category", catalog = "stock")
public class Category {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id") private Short id;
    @Column(name = "name", nullable = false, length = 25) private String name;
    @Column(name = "last_update", insertable = false, updatable = false) private Instant lastUpdate;

    public Short getId() { return id; }
    public void setId(Short id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
