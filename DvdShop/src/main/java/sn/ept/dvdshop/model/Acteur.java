package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "acteur", catalog = "stock")
public class Acteur extends BaseEntity {
    @Column(nullable = false, length = 60) private String prenom;
    @Column(nullable = false, length = 60) private String nom;
    @ManyToMany(mappedBy = "acteurs") private Set<Film> films = new HashSet<>();
    public String getPrenom() { return prenom; } public void setPrenom(String p) { prenom = p; }
    public String getNom() { return nom; } public void setNom(String n) { nom = n; }
}
