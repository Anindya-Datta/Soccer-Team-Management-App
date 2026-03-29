package com.example.soccermanager.model;

public class Team implements SoccerEntity {
    private final String id;
    private final String name;
    private final String country;
    private final String league;

    public Team(String name, String country, String league) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Team name cannot be empty");
        if (country == null || country.isEmpty()) throw new IllegalArgumentException("Country cannot be empty");
        if (league == null || league.isEmpty()) throw new IllegalArgumentException("League cannot be empty");

        this.id   = name.toLowerCase().replace(" ", "_");
        this.name = name;
        this.country = country;
        this.league  = league;
    }

    @Override public String getId()      { return id; }
    @Override public String getName()    { return name; }
    public    String getCountry()        { return country; }
    public    String getLeague()         { return league; }

    @Override
    public String toString() {
        return name + " · " + country + " · " + league;
    }
}