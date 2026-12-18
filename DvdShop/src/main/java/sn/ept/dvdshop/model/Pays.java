package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "pays", catalog = "client")
public class Pays extends BaseEntity {
    @Column(nullable = false, unique = true, length = 60) private String nom;
    @Column(length = 3) private String devise;
    public String getNom() { return nom; } public void setNom(String n) { nom = n; }
    public String getDevise() { return devise; } public void setDevise(String d) { devise = d; }
}
