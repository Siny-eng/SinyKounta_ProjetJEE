package sn.ept.dvdshop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@Entity @Table(name = "adresse", catalog = "client")
public class Adresse extends BaseEntity {
    @Column(nullable = false, length = 100) private String ligne1;
    @Column(length = 100) private String ligne2;
    @Column(length = 20) private String codePostal;
    @Column(length = 25) private String telephone;
    private Double latitude;
    private Double longitude;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Ville ville;
    public String getLigne1() { return ligne1; } public void setLigne1(String l) { ligne1 = l; }
    public Ville getVille() { return ville; } public void setVille(Ville v) { ville = v; }
}
