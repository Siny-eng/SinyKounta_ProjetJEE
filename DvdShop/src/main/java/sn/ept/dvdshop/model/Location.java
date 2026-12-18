package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "location", catalog = "boutique")
public class Location extends BaseEntity {
    @Column(nullable = false) private LocalDateTime dateLocation = LocalDateTime.now();
    private LocalDateTime dateRetourPrevue;
    private LocalDateTime dateRetour;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Exemplaire exemplaire;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Client client;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Employe employe;
    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL) private List<Paiement> paiements = new ArrayList<>();
    public LocalDateTime getDateRetour() { return dateRetour; } public void setDateRetour(LocalDateTime d) { dateRetour = d; }
}
