package com.example.soccermanager.repository;

import com.example.soccermanager.model.Team;

import java.util.List;

public class TeamRepository extends Repository<Team> {

    /** Convenience method — uses lambda internally */
    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equalsIgnoreCase(league));
    }

    public List<Team> filterByCountry(String country) {
        return filter(team -> team.getCountry().equalsIgnoreCase(country));
    }
}