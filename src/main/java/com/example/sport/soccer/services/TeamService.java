package com.example.sport.soccer.services;

import java.util.List;

import com.example.sport.soccer.models.Team;  // Changez ici

public interface TeamService {
    public List<Team> getAllTeams();  // Méthode pour récupérer toutes les équipes

    public Team updateTeam(Team team);  // Méthode pour mettre à jour une équipe

    public void deleteTeam(Long id);  // Méthode pour supprimer une équipe

    public Team addTeam(Team team);  // Méthode pour ajouter une équipe

    public Team findTeamById(Long id);  // Méthode pour rechercher une équipe par ID
}
