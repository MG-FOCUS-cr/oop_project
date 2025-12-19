package entities;

import java.util.*;
import enums.Level;
import exceptions.*;

public class Athlete extends Person {
    private boolean medicalReportValid;
    private Map<Discipline, Double> feesOwed;  // Discipline -> amount owed
    private double totalPaid;
    private List<Group> registeredGroups;

    public Athlete(String id, String lastName, String firstName, int age, boolean medicalReportValid) {
        super(id, lastName, firstName, age);
        this.medicalReportValid = medicalReportValid;
        this.feesOwed = new HashMap<>();
        this.totalPaid = 0.0;
        this.registeredGroups = new ArrayList<>();
    }

    // Determine the level based on age
    public Level determineLevel() {
        if (age > 3 && age < 9) return Level.CHILD;
        else if (age >= 10 && age < 15) return Level.CADET;
        else if (age >= 16 && age < 18) return Level.JUNIOR;
        else if (age >= 18) return Level.SENIOR;
        else return null; // Too young
    }

    public void registerToGroup(Group group) throws Exception {
        // Check medical report
        if (!medicalReportValid) {
            throw new InvalidMedicalReportException("Athlete must have a valid medical report");
        }

        // Check age for discipline
        if (age < group.getDiscipline().getMinAge()) {
            throw new InvalidAgeException("Athlete is too young for this discipline");
        }

        // Check if already registered in same discipline
        for (Group g : registeredGroups) {
            if (g.getDiscipline().equals(group.getDiscipline())) {
                throw new DuplicateRegistrationException("Athlete already registered in this discipline");
            }
        }

        // Check level match
        if (determineLevel() != group.getLevel()) {
            throw new InvalidLevelException("Athlete level doesn't match group level");
        }

        group.addAthlete(this);
        registeredGroups.add(group);
        feesOwed.put(group.getDiscipline(), group.getDiscipline().getMonthlyFee());
    }

    public void unregisterFromGroup(Group group) throws Exception {
        if (!registeredGroups.contains(group)) {
            throw new Exception("Athlete not registered in this group");
        }
        group.removeAthlete(this);
        registeredGroups.remove(group);
        feesOwed.remove(group.getDiscipline());
    }

    public void payFees(double amount) {
        totalPaid += amount;
    }

    // Advanced feature: Handle incomplete payments
    public void handleIncompletePayment() throws Exception {
        if (isFullyPaid()) return;
        
        double remaining = getTotalFeesOwed() - totalPaid;
        System.out.println("Incomplete payment detected. Remaining: " + remaining + " DA");
        
        // Remove from groups if payment is significantly incomplete
        if (totalPaid < getTotalFeesOwed() * 0.5) { // Less than 50% paid
            List<Group> groupsToRemove = new ArrayList<>(registeredGroups);
            for (Group group : groupsToRemove) {
                unregisterFromGroup(group);
                System.out.println("Removed from group: " + group.getDiscipline().getName());
            }
        }
    }

    public double getTotalFeesOwed() {
        return feesOwed.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    public boolean isFullyPaid() {
        return totalPaid >= getTotalFeesOwed();
    }

    public void displayGroups() {
        System.out.println("Groups for " + firstName + " " + lastName + ":");
        for (Group g : registeredGroups) {
            System.out.println("  - " + g.getDiscipline().getName() + " (" + g.getLevel() + ")");
        }
    }

    @Override
    public void afficherDetails() {
        System.out.println("=== Athlete Details ===");
        System.out.println("ID: " + id);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Level: " + determineLevel());
        System.out.println("Medical Report Valid: " + medicalReportValid);
        System.out.println("Total Fees Owed: " + getTotalFeesOwed() + " DA");
        System.out.println("Total Paid: " + totalPaid + " DA");
        System.out.println("Payment Status: " + (isFullyPaid() ? "PAID" : "UNPAID"));
    }

    // Getters
    public boolean isMedicalReportValid() { return medicalReportValid; }
    public List<Group> getRegisteredGroups() { return registeredGroups; }
    public double getTotalPaid() { return totalPaid; }
}
