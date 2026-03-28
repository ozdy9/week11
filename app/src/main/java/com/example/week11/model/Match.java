package com.example.week11.model;

import java.util.UUID;

public class Match implements SoccerEntity {

    private final String id;
    private String homeTeam;
    private String awayTeam;
    private String score;
    private String league;
    private String date;
    private String stadium;

    public Match(String homeTeam, String awayTeam, String score, String league, String date, String stadium) {
        this.id = UUID.randomUUID().toString();
        setHomeTeam(homeTeam);
        setAwayTeam(awayTeam);
        setScore(score);
        setLeague(league);
        setDate(date);
        setStadium(stadium);
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return homeTeam + " vs " + awayTeam;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public void setHomeTeam(String homeTeam) {
        if (homeTeam == null || homeTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Home team cannot be empty");
        }
        this.homeTeam = homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public void setAwayTeam(String awayTeam) {
        if (awayTeam == null || awayTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Away team cannot be empty");
        }
        this.awayTeam = awayTeam;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        if (score == null || score.trim().isEmpty()) {
            throw new IllegalArgumentException("Score cannot be empty");
        }
        this.score = score;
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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Date cannot be empty");
        }
        this.date = date;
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

    @Override
    public String toString() {
        return "Match{" +
                "homeTeam='" + homeTeam + '\'' +
                ", awayTeam='" + awayTeam + '\'' +
                ", score='" + score + '\'' +
                ", league='" + league + '\'' +
                ", date='" + date + '\'' +
                ", stadium='" + stadium + '\'' +
                '}';
    }
}