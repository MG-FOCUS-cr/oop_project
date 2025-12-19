package entities;

import java.util.*;

public class Coach extends Person {
    private int maxGroupsCapacity;
    private double hourlyRate;
    private List<Group> supervisedGroups;
    private double totalHoursWorked;  // Auto-calculated

    public Coach(String id, String lastName, String firstName, int age, int maxGroupsCapacity, double hourlyRate) {
        super(id, lastName, firstName, age);
        this.maxGroupsCapacity = maxGroupsCapacity;
        this.hourlyRate = hourlyRate;
        this.supervisedGroups = new ArrayList<>();
        this.totalHoursWorked = 0.0;
    }

    public void addGroup(Group group) throws Exception {
        if (supervisedGroups.size() >= maxGroupsCapacity) {
            throw new exceptions.CoachCapacityExceededException("Coach has reached maximum group capacity");
        }
        supervisedGroups.add(group);
        updateTotalHours();
    }

    public void removeGroup(Group group) {
        supervisedGroups.remove(group);
        updateTotalHours();
    }

    // Automatically recalculate total hours from all groups
    private void updateTotalHours() {
        totalHoursWorked = 0.0;
        for (Group group : supervisedGroups) {
            totalHoursWorked += group.getTotalSessionHours();
        }
    }

    public double calculateMonthlySalary() {
        return totalHoursWorked * hourlyRate;
    }

    public void displayGroups() {
        System.out.println("Groups supervised by Coach " + firstName + " " + lastName + ":");
        for (Group g : supervisedGroups) {
            System.out.println("  - " + g.getDiscipline().getName() + " (" + g.getLevel() + ")");
        }
    }

    @Override
    public void afficherDetails() {
        System.out.println("=== Coach Details ===");
        System.out.println("ID: " + id);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Max Groups Capacity: " + maxGroupsCapacity);
        System.out.println("Groups Supervised: " + supervisedGroups.size());
        System.out.println("Total Hours Worked: " + totalHoursWorked + " hours");
        System.out.println("Hourly Rate: " + hourlyRate + " DA");
        System.out.println("Monthly Salary: " + calculateMonthlySalary() + " DA");
    }

    // Getters
    public List<Group> getSupervisedGroups() { return supervisedGroups; }
    public boolean isAvailable() { return supervisedGroups.size() < maxGroupsCapacity; }
    public double getTotalHoursWorked() { return totalHoursWorked; }
    
    // Method to trigger recalculation (call when session is added/removed/modified)
    public void recalculateHours() {
        updateTotalHours();
    }
}
