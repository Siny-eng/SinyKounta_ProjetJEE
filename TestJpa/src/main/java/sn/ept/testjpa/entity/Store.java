package sn.ept.testjpa.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "store", catalog = "boutique")
public class Store {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "store_id") private Integer id;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_staff_id") private Staff managerStaff;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "address_id", nullable = false) private Address address;
    @Column(name = "last_update", insertable = false, updatable = false) private Instant lastUpdate;

    public Integer getId() { return id; }
    public Staff getManagerStaff() { return managerStaff; }
    public void setManagerStaff(Staff managerStaff) { this.managerStaff = managerStaff; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public Instant getLastUpdate() { return lastUpdate; }
}
