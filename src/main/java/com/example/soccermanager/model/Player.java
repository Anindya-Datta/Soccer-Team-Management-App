package com.example.soccermanager.model;

public class Player implements SoccerEntity {
    private final String id;
    private final String name;
    private final String position;
    private final String team;

    public Player(String name, String position, String team) {
        if (name == null || name.isEmpty())     throw new IllegalArgumentException("Player name cannot be empty");
        if (position == null || position.isEmpty()) throw new IllegalArgumentException("Position cannot be empty");
        if (team == null || team.isEmpty())     throw new IllegalArgumentException("Team cannot be empty");

        this.id       = name.toLowerCase().replace(" ", "_");
        this.name     = name;
        this.position = position;
        this.team     = team;
    }

    @Override public String getId()       { return id; }
    @Override public String getName()     { return name; }
    public    String getPosition()        { return position; }
    public    String getTeam()            { return team; }

    @Override
    public String toString() {
        return name + " · " + position + " · " + team;
    }
}