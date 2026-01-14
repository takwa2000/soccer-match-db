package com.example.sport.soccer.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Match {
    // Class fields and methods

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MATCH_ID")
    private Long id;

    @Column(name = "TeamOne", nullable = false)
    private String teamOne;

    @Column(name = "TeamTwo", nullable = false)
    private String teamTwo;

    @Column(name = "ScoreOne", nullable = false)
    private Integer scoreOne;

    @Column(name = "ScoreTwo", nullable = false)
    private Integer scoreTwo;

    // Constructeurs
    public Match(Long id, String teamOne, String teamTwo, Integer scoreOne, Integer scoreTwo) {
        this.id = id;
        this.teamOne = teamOne;
        this.teamTwo = teamTwo;
        this.scoreOne = scoreOne;
        this.scoreTwo = scoreTwo;
    }

    public Match() {
        // Constructeur par défaut
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTeamOne() {
        return teamOne;
    }

    public void setTeamOne(String teamOne) {
        this.teamOne = teamOne;
    }

    public String getTeamTwo() {
        return teamTwo;
    }

    public void setTeamTwo(String teamTwo) {
        this.teamTwo = teamTwo;
    }

    public Integer getScoreOne() {
        return scoreOne;
    }

    public void setScoreOne(Integer scoreOne) {
        this.scoreOne = scoreOne;
    }

    public Integer getScoreTwo() {
        return scoreTwo;
    }

    public void setScoreTwo(Integer scoreTwo) {
        this.scoreTwo = scoreTwo;
    }

    @Override
    public String toString() {
        return "Match [id=" + id + ", teamOne=" + teamOne + ", teamTwo=" + teamTwo + ", scoreOne=" + scoreOne
                + ", scoreTwo=" + scoreTwo + "]";
    }
}
