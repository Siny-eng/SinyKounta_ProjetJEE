package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "ville", catalog = "client",
    uniqueConstraints = @UniqueConstraint(columnNames = {"nom", "pays_id"}))
public class Ville extends BaseEntity {
    @Column(nullable = false, length = 60) private String nom;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Pays pays;
    public String getNom() { return nom; } public void setNom(String n) { nom = n; }
    public Pays getPays() { return pays; } public void setPays(Pays p) { pays = p; }
}
