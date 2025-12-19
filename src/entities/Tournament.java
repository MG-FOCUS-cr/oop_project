package entities;

import java.util.*;
import enums.Level;
import interfaces.Affichable;

public class Tournament implements Affichable {
    private String name;
    private String date;
    private Discipline discipline;
    private Level level;
    private List<Athlete> participants;
    private Map<Athlete, Integer> results;  // Athlete -> Ranking

    public Tournament(String name, String date, Discipline discipline, Level level) {
        this.name = name;
        this.date = date;
        this.discipline = discipline;
        this.level = level;
        this.participants = new ArrayList<>();
        this.results = new HashMap<>();
    }

    public void addParticipant(Athlete athlete) throws Exception {
        // Check if athlete is registered in this discipline
        boolean isInDiscipline = false;
        for (Group g : athlete.getRegisteredGroups()) {
            if (g.getDiscipline().equals(discipline) && g.getLevel() == level) {
                isInDiscipline = true;
                break;
            }
        }
        
        if (!isInDiscipline) {
            throw new Exception("Athlete must be registered in " + discipline.getName() + 
                              " at " + level + " level to participate");
        }
        
        participants.add(athlete);
    }

    public void removeParticipant(Athlete athlete) {
        participants.remove(athlete);
        results.remove(athlete);
    }

    public void generateResults() {
        List<Athlete> shuffled = new ArrayList<>(participants);
        Collections.shuffle(shuffled);
        
        for (int i = 0; i < shuffled.size(); i++) {
            results.put(shuffled.get(i), i + 1);  // Ranking from 1 to n
        }
    }

    @Override
    public void afficherDetails() {
        System.out.println("=== Tournament Details ===");
        System.out.println("Name: " + name);
        System.out.println("Date: " + date);
        System.out.println("Discipline: " + discipline.getName());
        System.out.println("Level: " + level);
        System.out.println("Participants: " + participants.size());
        
        if (!results.isEmpty()) {
            System.out.println("\nResults:");
            results.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(e -> System.out.println("  " + e.getValue() + ". " + 
                    e.getKey().getFirstName() + " " + e.getKey().getLastName()));
        }
    }

    // Getters
    public String getName() { return name; }
    public String getDate() { return date; }
    public List<Athlete> getParticipants() { return participants; }
}