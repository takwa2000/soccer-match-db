package com.example.sport.soccer.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sport.soccer.models.Team;  // Changez ici
import com.example.sport.soccer.repositories.TeamRepository;  // Changez ici

@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private TeamRepository teamRepository;  // Changez ici

    @Override
    public List<Team> getAllTeams() {
        return teamRepository.findAll();  // Récupère toutes les équipes
    }

    @Override
    public Team updateTeam(Team team) {
        return teamRepository.save(team);  // Met à jour l'équipe
    }

    @Override
    public void deleteTeam(Long id) {
        teamRepository.deleteById(id);  // Supprime une équipe par ID
    }

    @Override
    public Team addTeam(Team team) {
        return teamRepository.save(team);  // Ajoute une équipe
    }

    @Override
    public Team findTeamById(Long id) {
        return teamRepository.findById(id).orElse(null);  // Recherche une équipe par ID
    }
}
