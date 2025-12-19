package management;

import entities.*;
import enums.Level;
import java.util.*;

public class ClubManager {
    private List<Discipline> disciplines;
    private List<Athlete> athletes;
    private List<Coach> coaches;
    private List<Tournament> tournaments;

    public ClubManager() {
        this.disciplines = new ArrayList<>();
        this.athletes = new ArrayList<>();
        this.coaches = new ArrayList<>();
        this.tournaments = new ArrayList<>();
    }

    // Search methods
    public Athlete searchAthleteById(String id) {
        return athletes.stream()
            .filter(a -> a.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public List<Athlete> searchAthletesByDiscipline(Discipline discipline) {
        List<Athlete> result = new ArrayList<>();
        for (Athlete athlete : athletes) {
            for (Group g : athlete.getRegisteredGroups()) {
                if (g.getDiscipline().equals(discipline)) {
                    result.add(athlete);
                    break;
                }
            }
        }
        return result;
    }

    public List<Coach> searchAvailableCoaches() {
        List<Coach> available = new ArrayList<>();
        for (Coach coach : coaches) {
            if (coach.isAvailable()) {
                available.add(coach);
            }
        }
        return available;
    }

    public List<Tournament> searchTournamentsByDate(String date) {
        List<Tournament> result = new ArrayList<>();
        for (Tournament t : tournaments) {
            if (t.getDate().equals(date)) {
                result.add(t);
            }
        }
        return result;
    }

    // Statistics
    public int getTotalAthletes() {
        return athletes.size();
    }

    public Discipline getMostPopularDiscipline() {
        Map<Discipline, Integer> counts = new HashMap<>();
        for (Discipline d : disciplines) {
            int count = 0;
            for (Group g : d.getGroups()) {
                count += g.getAthletes().size();
            }
            counts.put(d, count);
        }
        return counts.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse(null);
    }

    public double getAverageAge() {
        return athletes.stream()
            .mapToInt(Athlete::getAge)
            .average()
            .orElse(0.0);
    }

    public double calculateMonthlyProfit() {
        double revenues = athletes.stream()
            .mapToDouble(Athlete::getTotalPaid)
            .sum();
        double expenses = coaches.stream()
            .mapToDouble(Coach::calculateMonthlySalary)
            .sum();
        return revenues - expenses;
    }

    // Getters to add entities
    public void addDiscipline(Discipline d) { disciplines.add(d); }
    public void addAthlete(Athlete a) { athletes.add(a); }
    public void addCoach(Coach c) { coaches.add(c); }
    public void addTournament(Tournament t) { tournaments.add(t); }
    
    public List<Discipline> getDisciplines() { return disciplines; }
    public List<Athlete> getAthletes() { return athletes; }
    public List<Coach> getCoaches() { return coaches; }
    public List<Tournament> getTournaments() { return tournaments; }
}