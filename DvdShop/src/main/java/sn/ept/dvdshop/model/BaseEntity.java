package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@MappedSuperclass
public abstract class BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Version private Long version;
    @Column(name = "date_maj") private LocalDateTime dateMaj;

    @PrePersist @PreUpdate void touch() { dateMaj = LocalDateTime.now(); }
    public Long getId() { return id; }
    public LocalDateTime getDateMaj() { return dateMaj; }
}
