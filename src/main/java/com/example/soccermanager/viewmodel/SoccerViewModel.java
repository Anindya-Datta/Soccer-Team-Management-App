package com.example.soccermanager.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.soccermanager.data.DataProvider;
import com.example.soccermanager.model.Match;
import com.example.soccermanager.model.Player;
import com.example.soccermanager.model.Team;
import com.example.soccermanager.repository.MatchRepository;
import com.example.soccermanager.repository.PlayerRepository;
import com.example.soccermanager.repository.TeamRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SoccerViewModel extends ViewModel {

    // Repositories
    private final TeamRepository   teamRepository   = new TeamRepository();
    private final PlayerRepository playerRepository = new PlayerRepository();
    private final MatchRepository  matchRepository  = new MatchRepository();

    // Observable data
    private final MutableLiveData<List<Team>>   teams   = new MutableLiveData<>();
    private final MutableLiveData<List<Player>> players = new MutableLiveData<>();
    private final MutableLiveData<List<Match>>  matches = new MutableLiveData<>();

    public SoccerViewModel() {
        DataProvider dp = new DataProvider();

        // Lambda usage #2 — method reference as Consumer lambda
        dp.createSampleTeams().forEach(teamRepository::add);
        dp.createSamplePlayers().forEach(playerRepository::add);
        dp.createSampleMatches().forEach(matchRepository::add);

        teams.setValue(teamRepository.getAll());
        players.setValue(playerRepository.getAll());
        matches.setValue(matchRepository.getAll());
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public LiveData<List<Team>>   getTeams()   { return teams; }
    public LiveData<List<Player>> getPlayers() { return players; }
    public LiveData<List<Match>>  getMatches() { return matches; }

    // ── Search (lambda filtering) ─────────────────────────────────────────────

    /**
     * Lambda usage #3 — multi-field search using Predicate lambdas passed to Repository.filter()
     */
    public void searchTeams(String query) {
        if (query == null || query.trim().isEmpty()) {
            teams.setValue(teamRepository.getAll());
            return;
        }
        String q = query.toLowerCase().trim();
        teams.setValue(teamRepository.filter(team ->
                team.getName().toLowerCase().contains(q) ||
                        team.getLeague().toLowerCase().contains(q) ||
                        team.getCountry().toLowerCase().contains(q)
        ));
    }

    public void searchPlayers(String query) {
        if (query == null || query.trim().isEmpty()) {
            players.setValue(playerRepository.getAll());
            return;
        }
        String q = query.toLowerCase().trim();
        players.setValue(playerRepository.filter(player ->
                player.getName().toLowerCase().contains(q) ||
                        player.getPosition().toLowerCase().contains(q) ||
                        player.getTeam().toLowerCase().contains(q)
        ));
    }

    public void searchMatches(String query) {
        if (query == null || query.trim().isEmpty()) {
            matches.setValue(matchRepository.getAll());
            return;
        }
        String q = query.toLowerCase().trim();
        matches.setValue(matchRepository.filter(match ->
                match.getHomeTeam().toLowerCase().contains(q) ||
                        match.getAwayTeam().toLowerCase().contains(q)
        ));
    }

    // ── Sort (lambda Comparators) ─────────────────────────────────────────────

    /**
     * Lambda usage #4 — Comparator lambdas for sorting via Stream API
     */
    public void sortTeams(String by) {
        List<Team> all = teamRepository.getAll();
        Comparator<Team> comparator;
        switch (by) {
            case "league":  comparator = Comparator.comparing(Team::getLeague);  break;
            case "country": comparator = Comparator.comparing(Team::getCountry); break;
            default:        comparator = Comparator.comparing(Team::getName);    break;
        }
        teams.setValue(all.stream().sorted(comparator).collect(Collectors.toList()));
    }

    public void sortPlayers(String by) {
        List<Player> all = playerRepository.getAll();
        Comparator<Player> comparator;
        switch (by) {
            case "position": comparator = Comparator.comparing(Player::getPosition); break;
            case "team":     comparator = Comparator.comparing(Player::getTeam);     break;
            default:         comparator = Comparator.comparing(Player::getName);     break;
        }
        players.setValue(all.stream().sorted(comparator).collect(Collectors.toList()));
    }

    public void sortMatches(String by) {
        List<Match> all = matchRepository.getAll();
        Comparator<Match> comparator;
        switch (by) {
            case "score":    comparator = Comparator.comparing(Match::getScore);    break;
            case "awayTeam": comparator = Comparator.comparing(Match::getAwayTeam); break;
            default:         comparator = Comparator.comparing(Match::getHomeTeam); break;
        }
        matches.setValue(all.stream().sorted(comparator).collect(Collectors.toList()));
    }

    // ── Iterator demo (used by fragment to traverse teams) ────────────────────

    public String iterateTeamsWithCustomIterator() {
        com.example.soccermanager.iterator.TeamIterator it =
                new com.example.soccermanager.iterator.TeamIterator(teamRepository.getAll());
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next().getName()).append("\n");
        }
        return sb.toString();
    }
}