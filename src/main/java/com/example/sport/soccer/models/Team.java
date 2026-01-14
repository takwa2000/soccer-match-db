package com.example.sport.soccer.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.util.List;

@Entity
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TEAM_ID")
    private Long id;

    @Column(name = "TeamName", nullable = false)
    private String name;

    @Column(name = "CoachName", nullable = false)
    private String coachName;

    @Column(name = "Country", nullable = true)
    private String country;

    // Si tu veux lister les joueurs d'une équipe, tu peux l'ajouter ici
    // @OneToMany(mappedBy = "team") // Ceci est un exemple d'association avec Player
    // private List<Player> players;

    public Team() {
        super();
    }

    public Team(Long id, String name, String coachName, String country) {
        this.id = id;
        this.name = name;
        this.coachName = coachName;
        this.country = country;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Team [id=" + id + ", name=" + name + ", coachName=" + coachName + ", country=" + country + "]";
    }
}
