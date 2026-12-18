package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "langue", catalog = "stock")
public class Langue extends BaseEntity {
    @Column(nullable = false, unique = true, length = 30) private String nom;
    public String getNom() { return nom; } public void setNom(String n) { nom = n; }
}
