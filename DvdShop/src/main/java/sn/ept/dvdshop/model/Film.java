package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "film", catalog = "stock", indexes = @Index(columnList = "titre"))
public class Film extends BaseEntity {
    public enum Classification { G, PG, PG_13, R, NC_17 }
    public enum Bonus { TRAILERS, COMMENTAIRES, SCENES_SUPPRIMEES, COULISSES }
    @Column(nullable = false, length = 200) private String titre;
    @Column(columnDefinition = "TEXT") private String description;
    private Integer anneeSortie;
    private Integer dureeMinutes;
    @Column(nullable = false, precision = 6, scale = 2) private BigDecimal tarifLocation = new BigDecimal("4.99");
    @Column(nullable = false) private Integer dureeLocationJours = 3;
    @Column(nullable = false, precision = 7, scale = 2) private BigDecimal coutRemplacement = new BigDecimal("19.99");
    @Enumerated(EnumType.STRING) @Column(length = 8) private Classification classification = Classification.G;
    @ElementCollection @Enumerated(EnumType.STRING)
    @CollectionTable(name = "film_bonus", catalog = "stock", joinColumns = @JoinColumn(name = "film_id"))
    private Set<Bonus> bonus = new HashSet<>();
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Langue langue;
    @ManyToOne(fetch = FetchType.LAZY) private Langue langueOriginale;
    @ManyToMany @JoinTable(name = "film_acteur", catalog = "stock",
        joinColumns = @JoinColumn(name = "film_id"), inverseJoinColumns = @JoinColumn(name = "acteur_id"))
    private Set<Acteur> acteurs = new HashSet<>();
    @ManyToMany @JoinTable(name = "film_categorie", catalog = "stock",
        joinColumns = @JoinColumn(name = "film_id"), inverseJoinColumns = @JoinColumn(name = "categorie_id"))
    private Set<Categorie> categories = new HashSet<>();
    public String getTitre() { return titre; } public void setTitre(String t) { titre = t; }
    public Set<Acteur> getActeurs() { return acteurs; }
    public Set<Categorie> getCategories() { return categories; }
}
