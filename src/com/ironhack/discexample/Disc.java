package com.ironhack.discexample;

public class Disc {
    private String artist;
    private String title;
    private int year;
    private double duration; // in minutes, for example

    // Constructor
    public Disc(String artist, String title, int year, double duration) {
        this.artist = artist;
        this.title = title;
        this.year = year;
        this.duration = duration;
    }

    // Getters and Setters
    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    // toString method
    @Override
    public String toString() {
        return "Disc{" +
                "artist='" + artist + '\'' +
                ", title='" + title + '\'' +
                ", year=" + year +
                ", duration=" + duration +
                " mins}";
    }
}