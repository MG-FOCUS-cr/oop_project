package main;

import entities.*;
import enums.Level;
import management.ClubManager;
import management.FileManager;
import java.util.Scanner;
import java.util.List;

public class Main {
    private static ClubManager clubManager = new ClubManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Try to load existing data first
        FileManager.loadClubData(clubManager);
        
        // If no data was loaded, initialize with test data
        if (clubManager.getDisciplines().isEmpty()) {
            initializeTestData();
        }
        
        while (true) {
            displayMainMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (choice) {
                    case 1: manageAthletes(); break;
                    case 2: manageCoaches(); break;
                    case 3: manageDisciplines(); break;
                    case 4: manageGroups(); break;
                    case 5: manageTournaments(); break;
                    case 6: searchMenu(); break;
                    case 7: displayStatistics(); break;
                    case 8: 
                        FileManager.saveClubData(clubManager);
                        break;
                    case 0: 
                        System.out.println("Saving data before exit...");
                        FileManager.saveClubData(clubManager);
                        System.out.println("Goodbye!");
                        return;
                    default: 
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void displayMainMenu() {
        System.out.println("\n========== SPORTS CLUB MANAGEMENT ==========");
        System.out.println("1. Manage Athletes");
        System.out.println("2. Manage Coaches");
        System.out.println("3. Manage Disciplines");
        System.out.println("4. Manage Groups");
        System.out.println("5. Manage Tournaments");
        System.out.println("6. Search");
        System.out.println("7. Statistics");
        System.out.println("8. Save Data");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }

    private static void initializeTestData() {
        // Create disciplines
        Discipline karate = new Discipline("Karate", "Traditional martial art", 5, 3000, 12, 6);
        Discipline judo = new Discipline("Judo", "Grappling martial art", 4, 2500, 10, 6);
        Discipline boxing = new Discipline("Boxing", "Combat sport", 3, 3500, 8, 10);
        
        clubManager.addDiscipline(karate);
        clubManager.addDiscipline(judo);
        clubManager.addDiscipline(boxing);

        // Create coaches
        Coach coach1 = new Coach("C001", "Benali", "Ahmed", 35, 3, 500);
        Coach coach2 = new Coach("C002", "Taleb", "Farid", 40, 2, 600);
        
        clubManager.addCoach(coach1);
        clubManager.addCoach(coach2);

        // Create groups and athletes
        try {
            Group karateKids = new Group("G001", karate, Level.CHILD, 10);
            Group judoSeniors = new Group("G002", judo, Level.SENIOR, 8);
            
            karate.createGroup(karateKids);
            judo.createGroup(judoSeniors);
            
            // Add sessions
            karateKids.addSession(new Session("Dojo A", "Monday", "16:00", 1.5));
            karateKids.addSession(new Session("Dojo A", "Wednesday", "16:00", 1.5));
            judoSeniors.addSession(new Session("Dojo B", "Tuesday", "18:00", 2.0));
            
            // Assign coaches
            karateKids.changeCoach(coach1);
            judoSeniors.changeCoach(coach2);
            
            // Create sample athletes
            Athlete athlete1 = new Athlete("A001", "Amara", "Yacine", 7, true);
            Athlete athlete2 = new Athlete("A002", "Benaissa", "Sara", 25, true);
            
            clubManager.addAthlete(athlete1);
            clubManager.addAthlete(athlete2);
            
            // Register athletes
            athlete1.registerToGroup(karateKids);
            athlete2.registerToGroup(judoSeniors);
            
        } catch (Exception e) {
            System.out.println("Error initializing: " + e.getMessage());
        }

        System.out.println("Test data initialized successfully!");
    }

    private static void manageAthletes() {
        while (true) {
            System.out.println("\n--- Athlete Management ---");
            System.out.println("1. Add Athlete");
            System.out.println("2. Register to Group");
            System.out.println("3. Unregister from Group");
            System.out.println("4. Pay Fees");
            System.out.println("5. Display Athlete Details");
            System.out.println("6. Display Athlete Groups");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (choice) {
                    case 1: addAthlete(); break;
                    case 2: registerAthleteToGroup(); break;
                    case 3: unregisterAthleteFromGroup(); break;
                    case 4: payAthleteFees(); break;
                    case 5: displayAthleteDetails(); break;
                    case 6: displayAthleteGroups(); break;
                    case 0: return;
                    default: System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addAthlete() {
        System.out.print("Enter athlete ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Medical report valid (true/false): ");
        boolean medicalValid = scanner.nextBoolean();
        scanner.nextLine();
        
        Athlete athlete = new Athlete(id, lastName, firstName, age, medicalValid);
        clubManager.addAthlete(athlete);
        System.out.println("Athlete added successfully!");
    }

    private static void registerAthleteToGroup() throws Exception {
        System.out.print("Enter athlete ID: ");
        String athleteId = scanner.nextLine();
        Athlete athlete = clubManager.searchAthleteById(athleteId);
        if (athlete == null) {
            System.out.println("Athlete not found!");
            return;
        }
        
        displayAvailableGroups();
        System.out.print("Enter group ID: ");
        String groupId = scanner.nextLine();
        Group group = findGroupById(groupId);
        if (group == null) {
            System.out.println("Group not found!");
            return;
        }
        
        athlete.registerToGroup(group);
        System.out.println("Athlete registered successfully!");
    }

    private static void unregisterAthleteFromGroup() throws Exception {
        System.out.print("Enter athlete ID: ");
        String athleteId = scanner.nextLine();
        Athlete athlete = clubManager.searchAthleteById(athleteId);
        if (athlete == null) {
            System.out.println("Athlete not found!");
            return;
        }
        
        athlete.displayGroups();
        System.out.print("Enter group ID to unregister from: ");
        String groupId = scanner.nextLine();
        Group group = findGroupById(groupId);
        if (group == null) {
            System.out.println("Group not found!");
            return;
        }
        
        athlete.unregisterFromGroup(group);
        System.out.println("Athlete unregistered successfully!");
    }

    private static void payAthleteFees() {
        System.out.print("Enter athlete ID: ");
        String athleteId = scanner.nextLine();
        Athlete athlete = clubManager.searchAthleteById(athleteId);
        if (athlete == null) {
            System.out.println("Athlete not found!");
            return;
        }
        
        System.out.println("Total fees owed: " + athlete.getTotalFeesOwed() + " DA");
        System.out.print("Enter payment amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        
        athlete.payFees(amount);
        System.out.println("Payment processed. Status: " + (athlete.isFullyPaid() ? "PAID" : "UNPAID"));
    }

    private static void displayAthleteDetails() {
        System.out.print("Enter athlete ID: ");
        String athleteId = scanner.nextLine();
        Athlete athlete = clubManager.searchAthleteById(athleteId);
        if (athlete == null) {
            System.out.println("Athlete not found!");
            return;
        }
        athlete.afficherDetails();
    }

    private static void displayAthleteGroups() {
        System.out.print("Enter athlete ID: ");
        String athleteId = scanner.nextLine();
        Athlete athlete = clubManager.searchAthleteById(athleteId);
        if (athlete == null) {
            System.out.println("Athlete not found!");
            return;
        }
        athlete.displayGroups();
    }

    private static void manageCoaches() {
        while (true) {
            System.out.println("\n--- Coach Management ---");
            System.out.println("1. Add Coach");
            System.out.println("2. Assign Group to Coach");
            System.out.println("3. Remove Group from Coach");
            System.out.println("4. Calculate Coach Salary");
            System.out.println("5. Display Coach Details");
            System.out.println("6. Display Coach Groups");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (choice) {
                    case 1: addCoach(); break;
                    case 2: assignGroupToCoach(); break;
                    case 3: removeGroupFromCoach(); break;
                    case 4: calculateCoachSalary(); break;
                    case 5: displayCoachDetails(); break;
                    case 6: displayCoachGroups(); break;
                    case 0: return;
                    default: System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addCoach() {
        System.out.print("Enter coach ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Enter max groups capacity: ");
        int maxGroups = scanner.nextInt();
        System.out.print("Enter hourly rate: ");
        double hourlyRate = scanner.nextDouble();
        scanner.nextLine();
        
        Coach coach = new Coach(id, lastName, firstName, age, maxGroups, hourlyRate);
        clubManager.addCoach(coach);
        System.out.println("Coach added successfully!");
    }

    private static void assignGroupToCoach() throws Exception {
        System.out.print("Enter coach ID: ");
        String coachId = scanner.nextLine();
        Coach coach = findCoachById(coachId);
        if (coach == null) {
            System.out.println("Coach not found!");
            return;
        }
        
        displayAvailableGroups();
        System.out.print("Enter group ID: ");
        String groupId = scanner.nextLine();
        Group group = findGroupById(groupId);
        if (group == null) {
            System.out.println("Group not found!");
            return;
        }
        
        group.changeCoach(coach);
        System.out.println("Group assigned to coach successfully!");
    }

    private static void removeGroupFromCoach() {
        System.out.print("Enter coach ID: ");
        String coachId = scanner.nextLine();
        Coach coach = findCoachById(coachId);
        if (coach == null) {
            System.out.println("Coach not found!");
            return;
        }
        
        coach.displayGroups();
        System.out.print("Enter group ID to remove: ");
        String groupId = scanner.nextLine();
        Group group = findGroupById(groupId);
        if (group == null) {
            System.out.println("Group not found!");
            return;
        }
        
        coach.removeGroup(group);
        System.out.println("Group removed from coach successfully!");
    }

    private static void calculateCoachSalary() {
        System.out.print("Enter coach ID: ");
        String coachId = scanner.nextLine();
        Coach coach = findCoachById(coachId);
        if (coach == null) {
            System.out.println("Coach not found!");
            return;
        }
        
        System.out.println("Monthly salary: " + coach.calculateMonthlySalary() + " DA");
    }

    private static void displayCoachDetails() {
        System.out.print("Enter coach ID: ");
        String coachId = scanner.nextLine();
        Coach coach = findCoachById(coachId);
        if (coach == null) {
            System.out.println("Coach not found!");
            return;
        }
        coach.afficherDetails();
    }

    private static void displayCoachGroups() {
        System.out.print("Enter coach ID: ");
        String coachId = scanner.nextLine();
        Coach coach = findCoachById(coachId);
        if (coach == null) {
            System.out.println("Coach not found!");
            return;
        }
        coach.displayGroups();
    }

    private static void manageDisciplines() {
        while (true) {
            System.out.println("\n--- Discipline Management ---");
            System.out.println("1. Add Discipline");
            System.out.println("2. Display Discipline Details");
            System.out.println("3. Display Discipline Groups");
            System.out.println("4. Check Registration Status");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (choice) {
                    case 1: addDiscipline(); break;
                    case 2: displayDisciplineDetails(); break;
                    case 3: displayDisciplineGroups(); break;
                    case 4: checkRegistrationStatus(); break;
                    case 0: return;
                    default: System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addDiscipline() {
        System.out.print("Enter discipline name: ");
        String name = scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        System.out.print("Enter max groups: ");
        int maxGroups = scanner.nextInt();
        System.out.print("Enter monthly fee: ");
        double monthlyFee = scanner.nextDouble();
        System.out.print("Enter max sessions per month: ");
        int maxSessions = scanner.nextInt();
        System.out.print("Enter minimum age: ");
        int minAge = scanner.nextInt();
        scanner.nextLine();
        
        Discipline discipline = new Discipline(name, description, maxGroups, monthlyFee, maxSessions, minAge);
        clubManager.addDiscipline(discipline);
        System.out.println("Discipline added successfully!");
    }

    private static void displayDisciplineDetails() {
        System.out.print("Enter discipline name: ");
        String name = scanner.nextLine();
        Discipline discipline = findDisciplineByName(name);
        if (discipline == null) {
            System.out.println("Discipline not found!");
            return;
        }
        discipline.afficherDetails();
    }

    private static void displayDisciplineGroups() {
        System.out.print("Enter discipline name: ");
        String name = scanner.nextLine();
        Discipline discipline = findDisciplineByName(name);
        if (discipline == null) {
            System.out.println("Discipline not found!");
            return;
        }
        discipline.displayGroups();
    }

    private static void checkRegistrationStatus() {
        System.out.print("Enter discipline name: ");
        String name = scanner.nextLine();
        Discipline discipline = findDisciplineByName(name);
        if (discipline == null) {
            System.out.println("Discipline not found!");
            return;
        }
        
        if (discipline.canOpenRegistration()) {
            System.out.println("Registration can be opened for " + name);
        } else {
            System.out.println("Registration is full for " + name);
        }
    }

    private static void manageGroups() {
        while (true) {
            System.out.println("\n--- Group Management ---");
            System.out.println("1. Create Group");
            System.out.println("2. Add Session to Group");
            System.out.println("3. Remove Session from Group");
            System.out.println("4. Modify Session");
            System.out.println("5. Display Group Details");
            System.out.println("6. Verify Athletes Level");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (choice) {
                    case 1: createGroup(); break;
                    case 2: addSessionToGroup(); break;
                    case 3: removeSessionFromGroup(); break;
                    case 4: modifySession(); break;
                    case 5: displayGroupDetails(); break;
                    case 6: verifyAthletesLevel(); break;
                    case 0: return;
                    default: System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void createGroup() throws Exception {
        System.out.print("Enter group ID: ");
        String id = scanner.nextLine();
        
        System.out.println("Available disciplines:");
        for (Discipline d : clubManager.getDisciplines()) {
            System.out.println("- " + d.getName());
        }
        System.out.print("Enter discipline name: ");
        String disciplineName = scanner.nextLine();
        Discipline discipline = findDisciplineByName(disciplineName);
        if (discipline == null) {
            System.out.println("Discipline not found!");
            return;
        }
        
        System.out.println("Available levels: CHILD, CADET, JUNIOR, SENIOR");
        System.out.print("Enter level: ");
        String levelStr = scanner.nextLine();
        Level level = Level.valueOf(levelStr.toUpperCase());
        
        System.out.print("Enter capacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine();
        
        Group group = new Group(id, discipline, level, capacity);
        discipline.createGroup(group);
        System.out.println("Group created successfully!");
    }

    private static void addSessionToGroup() throws Exception {
        System.out.print("Enter group ID: ");
        String groupId = scanner.nextLine();
        Group group = findGroupById(groupId);
        if (group == null) {
            System.out.println("Group not found!");
            return;
        }
        
        System.out.print("Enter place: ");
        String place = scanner.nextLine();
        System.out.print("Enter day: ");
        String day = scanner.nextLine();
        System.out.print("Enter time: ");
        String time = scanner.nextLine();
        System.out.print("Enter duration (hours): ");
        double duration = scanner.nextDouble();
        scanner.nextLine();
        
        Session session = new Session(place, day, time, duration);
        group.addSession(session);
        System.out.println("Session added successfully!");
    }

    private static void removeSessionFromGroup() {
        System.out.print("Enter group ID: ");
        String groupId = scanner.nextLine();
        Group group = findGroupById(groupId);
        if (group == null) {
            System.out.println("Group not found!");
            return;
        }
        
        System.out.println("Current sessions:");
        List<Session> sessions = group.getSessions();
        for (int i = 0; i < sessions.size(); i++) {
            System.out.print(i + ". ");
            sessions.get(i).afficherDetails();
        }
        
        System.out.print("Enter session index to remove: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        
        if (index >= 0 && index < sessions.size()) {
            group.removeSession(sessions.get(index));
            System.out.println("Session removed successfully!");
        } else {
            System.out.println("Invalid session index!");
        }
    }

    private static void modifySession() {
        System.out.print("Enter group ID: ");
        String groupId = scanner.nextLine();
        Group group = findGroupById(groupId);
        if (group == null) {
            System.out.println("Group not found!");
            return;
        }
        
        System.out.println("Current sessions:");
        List<Session> sessions = group.getSessions();
        for (int i = 0; i < sessions.size(); i++) {
            System.out.print(i + ". ");
            sessions.get(i).afficherDetails();
        }
        
        System.out.print("Enter session index to modify: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        
        if (index < 0 || index >= sessions.size()) {
            System.out.println("Invalid session index!");
            return;
        }
        
        Session session = sessions.get(index);
        System.out.print("New place (or press Enter to keep current): ");
        String newPlace = scanner.nextLine();
        System.out.print("New day (or press Enter to keep current): ");
        String newDay = scanner.nextLine();
        System.out.print("New time (or press Enter to keep current): ");
        String newTime = scanner.nextLine();
        System.out.print("New duration (or -1 to keep current): ");
        double newDuration = scanner.nextDouble();
        scanner.nextLine();
        
        group.modifySession(session, 
            newPlace.isEmpty() ? null : newPlace,
            newDay.isEmpty() ? null : newDay,
            newTime.isEmpty() ? null : newTime,
            newDuration == -1 ? null : newDuration);
        
        System.out.println("Session modified successfully!");
    }

    private static void displayGroupDetails() {
        System.out.print("Enter group ID: ");
        String groupId = scanner.nextLine();
        Group group = findGroupById(groupId);
        if (group == null) {
            System.out.println("Group not found!");
            return;
        }
        group.afficherDetails();
    }

    private static void verifyAthletesLevel() {
        System.out.print("Enter group ID: ");
        String groupId = scanner.nextLine();
        Group group = findGroupById(groupId);
        if (group == null) {
            System.out.println("Group not found!");
            return;
        }
        
        if (group.verifyAthletesLevel()) {
            System.out.println("All athletes match the group level.");
        } else {
            System.out.println("Some athletes don't match the group level!");
        }
    }

    private static void manageTournaments() {
        while (true) {
            System.out.println("\n--- Tournament Management ---");
            System.out.println("1. Create Tournament");
            System.out.println("2. Add Participant");
            System.out.println("3. Remove Participant");
            System.out.println("4. Generate Results");
            System.out.println("5. Display Tournament Details");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (choice) {
                    case 1: createTournament(); break;
                    case 2: addTournamentParticipant(); break;
                    case 3: removeTournamentParticipant(); break;
                    case 4: generateTournamentResults(); break;
                    case 5: displayTournamentDetails(); break;
                    case 0: return;
                    default: System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void createTournament() {
        System.out.print("Enter tournament name: ");
        String name = scanner.nextLine();
        System.out.print("Enter date: ");
        String date = scanner.nextLine();
        
        System.out.println("Available disciplines:");
        for (Discipline d : clubManager.getDisciplines()) {
            System.out.println("- " + d.getName());
        }
        System.out.print("Enter discipline name: ");
        String disciplineName = scanner.nextLine();
        Discipline discipline = findDisciplineByName(disciplineName);
        if (discipline == null) {
            System.out.println("Discipline not found!");
            return;
        }
        
        System.out.println("Available levels: CHILD, CADET, JUNIOR, SENIOR");
        System.out.print("Enter level: ");
        String levelStr = scanner.nextLine();
        Level level = Level.valueOf(levelStr.toUpperCase());
        
        Tournament tournament = new Tournament(name, date, discipline, level);
        clubManager.addTournament(tournament);
        System.out.println("Tournament created successfully!");
    }

    private static void addTournamentParticipant() throws Exception {
        System.out.print("Enter tournament name: ");
        String tournamentName = scanner.nextLine();
        Tournament tournament = findTournamentByName(tournamentName);
        if (tournament == null) {
            System.out.println("Tournament not found!");
            return;
        }
        
        System.out.print("Enter athlete ID: ");
        String athleteId = scanner.nextLine();
        Athlete athlete = clubManager.searchAthleteById(athleteId);
        if (athlete == null) {
            System.out.println("Athlete not found!");
            return;
        }
        
        tournament.addParticipant(athlete);
        System.out.println("Participant added successfully!");
    }

    private static void removeTournamentParticipant() {
        System.out.print("Enter tournament name: ");
        String tournamentName = scanner.nextLine();
        Tournament tournament = findTournamentByName(tournamentName);
        if (tournament == null) {
            System.out.println("Tournament not found!");
            return;
        }
        
        System.out.print("Enter athlete ID: ");
        String athleteId = scanner.nextLine();
        Athlete athlete = clubManager.searchAthleteById(athleteId);
        if (athlete == null) {
            System.out.println("Athlete not found!");
            return;
        }
        
        tournament.removeParticipant(athlete);
        System.out.println("Participant removed successfully!");
    }

    private static void generateTournamentResults() {
        System.out.print("Enter tournament name: ");
        String tournamentName = scanner.nextLine();
        Tournament tournament = findTournamentByName(tournamentName);
        if (tournament == null) {
            System.out.println("Tournament not found!");
            return;
        }
        
        tournament.generateResults();
        System.out.println("Results generated successfully!");
    }

    private static void displayTournamentDetails() {
        System.out.print("Enter tournament name: ");
        String tournamentName = scanner.nextLine();
        Tournament tournament = findTournamentByName(tournamentName);
        if (tournament == null) {
            System.out.println("Tournament not found!");
            return;
        }
        tournament.afficherDetails();
    }

    private static void searchMenu() {
        while (true) {
            System.out.println("\n--- Search Menu ---");
            System.out.println("1. Search Athlete by ID");
            System.out.println("2. Search Athletes by Discipline");
            System.out.println("3. Search Available Coaches");
            System.out.println("4. Search Tournaments by Date");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1: searchAthleteById(); break;
                case 2: searchAthletesByDiscipline(); break;
                case 3: searchAvailableCoaches(); break;
                case 4: searchTournamentsByDate(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private static void searchAthleteById() {
        System.out.print("Enter athlete ID: ");
        String id = scanner.nextLine();
        Athlete athlete = clubManager.searchAthleteById(id);
        if (athlete != null) {
            athlete.afficherDetails();
        } else {
            System.out.println("Athlete not found!");
        }
    }

    private static void searchAthletesByDiscipline() {
        System.out.print("Enter discipline name: ");
        String disciplineName = scanner.nextLine();
        Discipline discipline = findDisciplineByName(disciplineName);
        if (discipline == null) {
            System.out.println("Discipline not found!");
            return;
        }
        
        List<Athlete> athletes = clubManager.searchAthletesByDiscipline(discipline);
        if (athletes.isEmpty()) {
            System.out.println("No athletes found in this discipline.");
        } else {
            System.out.println("Athletes in " + disciplineName + ":");
            for (Athlete athlete : athletes) {
                System.out.println("- " + athlete.getFirstName() + " " + athlete.getLastName() + " (" + athlete.getId() + ")");
            }
        }
    }

    private static void searchAvailableCoaches() {
        List<Coach> availableCoaches = clubManager.searchAvailableCoaches();
        if (availableCoaches.isEmpty()) {
            System.out.println("No available coaches found.");
        } else {
            System.out.println("Available coaches:");
            for (Coach coach : availableCoaches) {
                System.out.println("- " + coach.getFirstName() + " " + coach.getLastName() + " (" + coach.getId() + ")");
            }
        }
    }

    private static void searchTournamentsByDate() {
        System.out.print("Enter date: ");
        String date = scanner.nextLine();
        List<Tournament> tournaments = clubManager.searchTournamentsByDate(date);
        if (tournaments.isEmpty()) {
            System.out.println("No tournaments found on this date.");
        } else {
            System.out.println("Tournaments on " + date + ":");
            for (Tournament tournament : tournaments) {
                tournament.afficherDetails();
            }
        }
    }

    private static void displayStatistics() {
        System.out.println("\n========== CLUB STATISTICS ==========");
        System.out.println("Total Athletes: " + clubManager.getTotalAthletes());
        System.out.printf("Average Age: %.2f years\n", clubManager.getAverageAge());
        
        Discipline popular = clubManager.getMostPopularDiscipline();
        if (popular != null) {
            System.out.println("Most Popular Discipline: " + popular.getName());
        }
        
        System.out.printf("Monthly Profit: %.2f DA\n", clubManager.calculateMonthlyProfit());
    }

    // Helper methods
    private static void displayAvailableGroups() {
        System.out.println("Available groups:");
        for (Discipline d : clubManager.getDisciplines()) {
            for (Group g : d.getGroups()) {
                System.out.println("- " + g.getId() + " (" + d.getName() + " - " + g.getLevel() + ")");
            }
        }
    }

    private static Group findGroupById(String id) {
        for (Discipline d : clubManager.getDisciplines()) {
            for (Group g : d.getGroups()) {
                if (g.getId().equals(id)) {
                    return g;
                }
            }
        }
        return null;
    }

    private static Coach findCoachById(String id) {
        for (Coach c : clubManager.getCoaches()) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    private static Discipline findDisciplineByName(String name) {
        for (Discipline d : clubManager.getDisciplines()) {
            if (d.getName().equalsIgnoreCase(name)) {
                return d;
            }
        }
        return null;
    }

    private static Tournament findTournamentByName(String name) {
        for (Tournament t : clubManager.getTournaments()) {
            if (t.getName().equalsIgnoreCase(name)) {
                return t;
            }
        }
        return null;
    }
}