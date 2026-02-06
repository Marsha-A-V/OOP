/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.abstraction;

/**
 *
 * @author Group 26
 * Abstract base class representing a person.
 * Provides shared identity attributes.
 */
public abstract class Person {

    /** Unique ID for each person */
    private String id;

    /** Full name of the person */
    private String fullName;

    /**
     * Constructor.
     * 
     * @param id unique identifier
     * @param fullName full name
     */
    public Person(String id, String fullName) {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("ID cannot be null or empty");
        if (fullName == null || fullName.isEmpty()) throw new IllegalArgumentException("Full name cannot be null or empty");
        this.id = id;
        this.fullName = fullName;
    }

    // ===== GETTERS =====
    public String getId() { return id; }
    public String getFullName() { return fullName; }

    // ===== SETTERS =====
    public void setFullName(String fullName) {
        if (fullName == null || fullName.isEmpty()) throw new IllegalArgumentException("Full name cannot be null or empty");
        this.fullName = fullName;
    }
}

