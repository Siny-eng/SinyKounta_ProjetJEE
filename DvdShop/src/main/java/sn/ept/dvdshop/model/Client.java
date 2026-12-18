package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "client", catalog = "client")
public class Client extends BaseEntity {
    @Column(nullable = false, length = 60) private String prenom;
    @Column(nullable = false, length = 60) private String nom;
    @Column(unique = true, length = 100) private String email;
    @Column(nullable = false) private boolean actif = true;
    @ManyToOne(fetch = FetchType.LAZY) private Adresse adresse;
    /** Boutique d'inscription : simple information, le client peut louer dans toutes les boutiques. */
    @ManyToOne(fetch = FetchType.LAZY) private Boutique boutiqueInscription;
    public String getPrenom() { return prenom; } public void setPrenom(String p) { prenom = p; }
    public String getNom() { return nom; } public void setNom(String n) { nom = n; }
    public String getEmail() { return email; } public void setEmail(String e) { email = e; }
}
