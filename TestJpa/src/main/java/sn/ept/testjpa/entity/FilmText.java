package sn.ept.testjpa.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "film_text", catalog = "stock")
public class FilmText {
    @Id @Column(name = "film_id") private Integer id;
    @Column(name = "title", nullable = false) private String title;
    @Lob @Column(name = "description") private String description;

    public Integer getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
}
