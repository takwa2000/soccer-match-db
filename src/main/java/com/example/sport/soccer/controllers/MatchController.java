package com.example.sport.soccer.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sport.soccer.models.Match; // Changez ici
import com.example.sport.soccer.services.MatchService; // Changez ici

@CrossOrigin("*")
@RestController
@RequestMapping("api/matches")
public class MatchController {

    @Autowired
    private MatchService matchService; // Changez ici

    @GetMapping("")
    public List<Match> getAllMatches() { // Changez ici
        return matchService.getAllMatches(); // Changez ici
    }

    @GetMapping("/{id}")
    public Match getMatch(@PathVariable Long id) { // Changez ici
        return matchService.findMatchById(id); // Changez ici
    }

    @PostMapping("")
    public Match addMatch(@RequestBody Match m) { // Changez ici
        return matchService.addMatch(m); // Changez ici
    }
    
    @PutMapping("/{id}")
    public Match updateMatch(@PathVariable Long id ,@RequestBody Match m) { // Changez ici
        return matchService.updateMatch(m); // Changez ici
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        matchService.deleteMatch(id); // Changez ici
    }
}
