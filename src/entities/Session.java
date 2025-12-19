package entities;

import interfaces.Affichable;

public class Session implements Affichable {
    private String place;
    private String day;
    private String time;
    private double duration;  // in hours

    public Session(String place, String day, String time, double duration) {
        this.place = place;
        this.day = day;
        this.time = time;
        this.duration = duration;
    }

    @Override
    public void afficherDetails() {
        System.out.println("  Session: " + day + " at " + time + " (" + duration + "h) - " + place);
    }

    // Getters and Setters
    public String getPlace() { return place; }
    public String getDay() { return day; }
    public String getTime() { return time; }
    public double getDuration() { return duration; }

    public void setPlace(String place) { this.place = place; }
    public void setDay(String day) { this.day = day; }
    public void setTime(String time) { this.time = time; }
    public void setDuration(double duration) { this.duration = duration; }

    public boolean conflictsWith(Session other) {
        return this.day.equals(other.day) && this.time.equals(other.time);
    }
}
