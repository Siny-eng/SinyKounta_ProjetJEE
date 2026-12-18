package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

/** Copie physique d'un film dans une boutique (ancien "inventory"). */
@Entity @Table(name = "exemplaire", catalog = "stock")
public class Exemplaire extends BaseEntity {
    public enum Statut { DISPONIBLE, LOUE, PERDU, HORS_SERVICE }
    @Column(nullable = false, unique = true, length = 40) private String codeBarres;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 15) private Statut statut = Statut.DISPONIBLE;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Film film;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Boutique boutique;
    public String getCodeBarres() { return codeBarres; } public void setCodeBarres(String c) { codeBarres = c; }
    public Statut getStatut() { return statut; } public void setStatut(Statut s) { statut = s; }
}
