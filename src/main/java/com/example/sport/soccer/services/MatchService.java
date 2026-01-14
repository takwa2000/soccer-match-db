package com.example.sport.soccer.services;

import java.util.List;

import com.example.sport.soccer.models.Match; // Changez ici

public interface MatchService {
    public List<Match> getAllMatches(); // Méthode pour récupérer tous les matchs

    public Match updateMatch(Match match); // Méthode pour mettre à jour un match

    public void deleteMatch(Long id); // Méthode pour supprimer un match

    public Match addMatch(Match match); // Méthode pour ajouter un match

    public Match findMatchById(Long id); // Méthode pour rechercher un match par ID
}
