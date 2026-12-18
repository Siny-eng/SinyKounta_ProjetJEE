package sn.ept.testjpa.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "staff", catalog = "boutique")
public class Staff {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "staff_id") private Integer id;
    @Column(name = "first_name", nullable = false, length = 45) private String firstName;
    @Column(name = "last_name", nullable = false, length = 45) private String lastName;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "address_id", nullable = false) private Address address;
    @Lob @Basic(fetch = FetchType.LAZY) @Column(name = "picture") private byte[] picture;
    @Column(name = "email", length = 50) private String email;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false) private Store store;
    @Column(name = "active", nullable = false) private Boolean active = true;
    @Column(name = "username", nullable = false, length = 16) private String username;
    @Column(name = "password", length = 40) private String password;
    @Column(name = "last_update", insertable = false, updatable = false) private Instant lastUpdate;

    public Integer getId() { return id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public Address getAddress() { return address; }
    public Store getStore() { return store; }
    public void setStore(Store store) { this.store = store; }
    public String getEmail() { return email; }
    public Boolean getActive() { return active; }
    public String getUsername() { return username; }
}
