package com.example.soccermanager.iterator;

import com.example.soccermanager.model.Team;

import java.util.List;
import java.util.NoSuchElementException;

// Concrete iterator for Team collections — implements CustomIterator<T>
public class TeamIterator implements CustomIterator<Team> {

    private final List<Team> teams;
    private int cursor = 0;

    public TeamIterator(List<Team> teams) {
        if (teams == null) throw new IllegalArgumentException("Team list cannot be null");
        this.teams = teams;
    }

    @Override
    public boolean hasNext() {
        return cursor < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) throw new NoSuchElementException("No more teams in iterator");
        return teams.get(cursor++);
    }

    /** Resets the iterator back to the start */
    public void reset() { cursor = 0; }

    /** Returns the number of remaining elements */
    public int remaining() { return teams.size() - cursor; }
}