package entities;

import java.util.*;
import enums.Level;
import exceptions.*;
import interfaces.Affichable;

public class Group implements Affichable {
    private String id;
    private Discipline discipline;
    private Level level;
    private int capacity;
    private Coach coach;
    private List<Athlete> athletes;
    private List<Session> sessions;

    public Group(String id, Discipline discipline, Level level, int capacity) {
        this.id = id;
        this.discipline = discipline;
        this.level = level;
        this.capacity = capacity;
        this.athletes = new ArrayList<>();
        this.sessions = new ArrayList<>();
    }

    public void addAthlete(Athlete athlete) throws GroupCapacityExceededException, InvalidLevelException {
        if (athletes.size() >= capacity) {
            throw new GroupCapacityExceededException("Group has reached maximum capacity");
        }
        if (athlete.determineLevel() != level) {
            throw new InvalidLevelException("Athlete level doesn't match group level");
        }
        athletes.add(athlete);
    }

    public void removeAthlete(Athlete athlete) {
        athletes.remove(athlete);
    }

    public void changeCoach(Coach newCoach) throws Exception {
        if (coach != null) {
            coach.removeGroup(this);
        }
        this.coach = newCoach;
        newCoach.addGroup(this);
    }

    public void addSession(Session session) throws ScheduleConflictException {
        // Check for conflicts with other groups in the same discipline
        for (Group g : discipline.getGroups()) {
            if (g != this) {
                for (Session s : g.getSessions()) {
                    if (s.conflictsWith(session)) {
                        throw new ScheduleConflictException("Session conflicts with another group's schedule");
                    }
                }
            }
        }
        sessions.add(session);
        
        // Update coach hours if coach exists
        if (coach != null) {
            coach.recalculateHours();
        }
    }

    public void removeSession(Session session) {
        sessions.remove(session);
        if (coach != null) {
            coach.recalculateHours();
        }
    }

    public void modifySession(Session session, String newPlace, String newDay, String newTime, Double newDuration) {
        if (newPlace != null) session.setPlace(newPlace);
        if (newDay != null) session.setDay(newDay);
        if (newTime != null) session.setTime(newTime);
        if (newDuration != null) session.setDuration(newDuration);
        
        if (coach != null) {
            coach.recalculateHours();
        }
    }

    public double getTotalSessionHours() {
        return sessions.stream().mapToDouble(Session::getDuration).sum();
    }

    public boolean verifyAthletesLevel() {
        for (Athlete athlete : athletes) {
            if (athlete.determineLevel() != level) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void afficherDetails() {
        System.out.println("=== Group Details ===");
        System.out.println("ID: " + id);
        System.out.println("Discipline: " + discipline.getName());
        System.out.println("Level: " + level);
        System.out.println("Capacity: " + athletes.size() + "/" + capacity);
        System.out.println("Coach: " + (coach != null ? coach.getFirstName() + " " + coach.getLastName() : "None"));
        System.out.println("Sessions (" + sessions.size() + "):");
        for (Session s : sessions) {
            s.afficherDetails();
        }
        System.out.println("Total Hours: " + getTotalSessionHours());
    }

    // Getters
    public String getId() { return id; }
    public Discipline getDiscipline() { return discipline; }
    public Level getLevel() { return level; }
    public List<Athlete> getAthletes() { return athletes; }
    public List<Session> getSessions() { return sessions; }
    public Coach getCoach() { return coach; }
}
