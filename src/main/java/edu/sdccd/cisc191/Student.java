package edu.sdccd.cisc191;

public class Student {

    private final String name;
    private final double gpa;
    private final int id;

    Student(String name, double gpa, int id){

        // Providing individual errors for each argument helps with debugging.
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be null or blank.");
        }

        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("Student GPA must be in range 0.0-4.0");
        }

        if (id < 0) {
            throw new IllegalArgumentException("Student ID must not be a negative number.");
        }

        this.name = name;
        this.gpa = gpa;
        this.id = id;

    }

    public double getGpa() {
        return gpa;
    }

    public String getName(){
        return name;
    }

    public int getId(){
        return id;
    }

    @Override
    public String toString() {
        return String.format("Name: %s Gpa: %.1f Id: %d", name, gpa, id);
    }
}