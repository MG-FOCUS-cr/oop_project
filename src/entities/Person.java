package entities;

import interfaces.Affichable;
import enums.Level;

public abstract class Person implements Affichable {
    protected String id;
    protected String lastName;
    protected String firstName;
    protected int age;

    public Person(String id, String lastName, String firstName, int age) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.age = age;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public int getAge() { return age; }
    
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setAge(int age) { this.age = age; }

    @Override
    public abstract void afficherDetails();
}