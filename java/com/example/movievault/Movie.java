package com.example.movievault;

public class Movie {

    private String title;
    private int year;
    private String genre;
    private String poster;

    public Movie(String title, Integer year, String genre, String poster) {
        this.title = (title == null || title.isEmpty()) ? "Unknown Title" : title;
        this.year = (year == null || year <= 0) ? 0 : year;
        this.genre = (genre == null || genre.isEmpty()) ? "Unknown Genre" : genre;
        this.poster = (poster == null) ? "" : poster;
    }

    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getGenre() { return genre; }
    public String getPoster() { return poster; }
}