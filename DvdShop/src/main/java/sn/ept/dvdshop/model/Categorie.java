package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "categorie", catalog = "stock")
public class Categorie extends BaseEntity {
    @Column(nullable = false, unique = true, length = 40) private String nom;
    public String getNom() { return nom; } public void setNom(String n) { nom = n; }
}
