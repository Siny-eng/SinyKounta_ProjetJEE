package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "paiement", catalog = "boutique")
public class Paiement extends BaseEntity {
    public enum Mode { ESPECES, CARTE, WAVE, ORANGE_MONEY }
    @Column(nullable = false, precision = 8, scale = 2) private BigDecimal montant;
    @Column(nullable = false) private LocalDateTime datePaiement = LocalDateTime.now();
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 15) private Mode mode = Mode.ESPECES;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Location location;
    public BigDecimal getMontant() { return montant; } public void setMontant(BigDecimal m) { montant = m; }
}
