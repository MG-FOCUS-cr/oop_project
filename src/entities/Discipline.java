package entities;

import java.util.*;
import interfaces.Affichable;

public class Discipline implements Affichable {
    private String name;
    private String description;
    private int maxGroups;
    private double monthlyFee;
    private int maxSessionsPerMonth;
    private int minAge;
    private List<Group> groups;

    public Discipline(String name, String description, int maxGroups, double monthlyFee, 
                      int maxSessionsPerMonth, int minAge) {
        this.name = name;
        this.description = description;
        this.maxGroups = maxGroups;
        this.monthlyFee = monthlyFee;
        this.maxSessionsPerMonth = maxSessionsPerMonth;
        this.minAge = minAge;
        this.groups = new ArrayList<>();
    }

    public void createGroup(Group group) throws Exception {
        if (groups.size() >= maxGroups) {
            throw new Exception("Maximum number of groups reached for this discipline");
        }
        groups.add(group);
    }

    public void deleteGroup(Group group) {
        groups.remove(group);
    }

    public void displayGroups() {
        System.out.println("Groups for " + name + ":");
        for (Group g : groups) {
            System.out.println("  - " + g.getId() + " (" + g.getLevel() + ") - " + 
                             g.getAthletes().size() + " athletes");
        }
    }

    public boolean canOpenRegistration() {
        return groups.size() < maxGroups;
    }

    @Override
    public void afficherDetails() {
        System.out.println("=== Discipline Details ===");
        System.out.println("Name: " + name);
        System.out.println("Description: " + description);
        System.out.println("Monthly Fee: " + monthlyFee + " DA");
        System.out.println("Min Age: " + minAge);
        System.out.println("Max Groups: " + maxGroups);
        System.out.println("Current Groups: " + groups.size());
        System.out.println("Max Sessions/Month: " + maxSessionsPerMonth);
    }

    // Getters
    public String getName() { return name; }
    public double getMonthlyFee() { return monthlyFee; }
    public int getMinAge() { return minAge; }
    public List<Group> getGroups() { return groups; }
}
