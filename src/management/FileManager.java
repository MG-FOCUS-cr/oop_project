package management;

import entities.*;
import enums.Level;
import java.io.*;
import java.util.*;

public class FileManager {
    private static final String DATA_FILE = "club_data.txt";
    
    public static void saveClubData(ClubManager clubManager) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            // Save disciplines
            writer.println("DISCIPLINES");
            for (Discipline d : clubManager.getDisciplines()) {
                writer.println(d.getName() + ";" + d.getMonthlyFee() + ";" + d.getMinAge());
            }
            
            // Save athletes
            writer.println("ATHLETES");
            for (Athlete a : clubManager.getAthletes()) {
                writer.println(a.getId() + ";" + a.getLastName() + ";" + a.getFirstName() + 
                             ";" + a.getAge() + ";" + a.isMedicalReportValid() + ";" + a.getTotalPaid());
            }
            
            // Save coaches
            writer.println("COACHES");
            for (Coach c : clubManager.getCoaches()) {
                writer.println(c.getId() + ";" + c.getLastName() + ";" + c.getFirstName() + 
                             ";" + c.getAge() + ";" + c.getTotalHoursWorked());
            }
            
            // Save groups
            writer.println("GROUPS");
            for (Discipline d : clubManager.getDisciplines()) {
                for (Group g : d.getGroups()) {
                    writer.println(g.getId() + ";" + d.getName() + ";" + g.getLevel() + 
                                 ";" + g.getAthletes().size());
                }
            }
            
            System.out.println("Data saved successfully to " + DATA_FILE);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    public static void loadClubData(ClubManager clubManager) {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("No saved data found. Starting with fresh data.");
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            String section = "";
            
            while ((line = reader.readLine()) != null) {
                if (line.equals("DISCIPLINES") || line.equals("ATHLETES") || 
                    line.equals("COACHES") || line.equals("GROUPS")) {
                    section = line;
                    continue;
                }
                
                String[] parts = line.split(";");
                
                switch (section) {
                    case "DISCIPLINES":
                        if (parts.length >= 3) {
                            Discipline d = new Discipline(parts[0], "Loaded discipline", 
                                                        5, Double.parseDouble(parts[1]), 
                                                        12, Integer.parseInt(parts[2]));
                            clubManager.addDiscipline(d);
                        }
                        break;
                        
                    case "ATHLETES":
                        if (parts.length >= 6) {
                            Athlete a = new Athlete(parts[0], parts[1], parts[2], 
                                                  Integer.parseInt(parts[3]), 
                                                  Boolean.parseBoolean(parts[4]));
                            a.payFees(Double.parseDouble(parts[5]));
                            clubManager.addAthlete(a);
                        }
                        break;
                        
                    case "COACHES":
                        if (parts.length >= 5) {
                            Coach c = new Coach(parts[0], parts[1], parts[2], 
                                              Integer.parseInt(parts[3]), 3, 500);
                            clubManager.addCoach(c);
                        }
                        break;
                }
            }
            
            System.out.println("Data loaded successfully from " + DATA_FILE);
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}