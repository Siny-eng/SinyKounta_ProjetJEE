package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "boutique", catalog = "boutique")
public class Boutique extends BaseEntity {
    @Column(nullable = false, unique = true, length = 20) private String code;
    @Column(nullable = false, length = 100) private String nom;
    @Column(nullable = false) private boolean active = true;
    @ManyToOne(fetch = FetchType.LAZY) private Adresse adresse;
    @ManyToOne(fetch = FetchType.LAZY) private Employe responsable;
    public String getCode() { return code; } public void setCode(String c) { code = c; }
    public String getNom() { return nom; } public void setNom(String n) { nom = n; }
}
