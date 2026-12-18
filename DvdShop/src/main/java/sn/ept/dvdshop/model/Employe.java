package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "employe", catalog = "boutique")
public class Employe extends BaseEntity {
    public enum Role { ADMIN, GERANT, VENDEUR }
    @Column(nullable = false, length = 60) private String prenom;
    @Column(nullable = false, length = 60) private String nom;
    @Column(nullable = false, unique = true, length = 100) private String email;
    /** Hash BCrypt (jamais de mot de passe en clair ni SHA1). */
    @Column(nullable = false, length = 100) private String motDePasseHash;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 10) private Role role = Role.VENDEUR;
    @Column(nullable = false) private boolean actif = true;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Boutique boutique;
    public String getEmail() { return email; } public void setEmail(String e) { email = e; }
    public Role getRole() { return role; } public void setRole(Role r) { role = r; }
}
