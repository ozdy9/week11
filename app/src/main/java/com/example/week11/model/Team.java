package com.example.week11.model;

import java.util.UUID;

public class Team implements SoccerEntity {

    private final String id;
    private String name;
    private String country;
    private String league;
    private String stadium;
    private int foundedYear;

    public Team(String name, String country, String league, String stadium, int foundedYear) {
        this.id = UUID.randomUUID().toString();
        setName(name);
        setCountry(country);
        setLeague(league);
        setStadium(stadium);
        setFoundedYear(foundedYear);
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be empty");
        }
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be empty");
        }
        this.country = country;
    }

    public String getLeague() {
        return league;
    }

    public void setLeague(String league) {
        if (league == null || league.trim().isEmpty()) {
            throw new IllegalArgumentException("League cannot be empty");
        }
        this.league = league;
    }

    public String getStadium() {
        return stadium;
    }

    public void setStadium(String stadium) {
        if (stadium == null || stadium.trim().isEmpty()) {
            throw new IllegalArgumentException("Stadium cannot be empty");
        }
        this.stadium = stadium;
    }

    public int getFoundedYear() {
        return foundedYear;
    }

    public void setFoundedYear(int foundedYear) {
        if (foundedYear <= 0) {
            throw new IllegalArgumentException("Founded year must be valid");
        }
        this.foundedYear = foundedYear;
    }

    @Override
    public String toString() {
        return "Team{" +
                "name='" + name + '\'' +
                ", country='" + country + '\'' +
                ", league='" + league + '\'' +
                ", stadium='" + stadium + '\'' +
                ", foundedYear=" + foundedYear +
                '}';
    }
}
