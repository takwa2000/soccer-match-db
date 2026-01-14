package com.example.sport.soccer.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sport.soccer.models.Match; // Changez ici
import com.example.sport.soccer.repositories.MatchRepository; // Changez ici

@Service
public class MatchServiceImpl implements MatchService {

    @Autowired
    private MatchRepository matchRepository; // Changez ici

    @Override
    public List<Match> getAllMatches() {
        return matchRepository.findAll(); // Récupère tous les matchs
    }

    @Override
    public Match updateMatch(Match match) {
        return matchRepository.save(match); // Met à jour le match
    }

    @Override
    public void deleteMatch(Long id) {
        matchRepository.deleteById(id); // Supprime un match par ID
    }

    @Override
    public Match addMatch(Match match) {
        return matchRepository.save(match); // Ajoute un match
    }

    @Override
    public Match findMatchById(Long id) {
        return matchRepository.findById(id).orElse(null); // Recherche un match par ID
    }
}
