package edu.sdccd.cisc191;

public class Student {

    private final String name;
    private final double gpa;
    private final int id;

    Student(String name, double gpa, int id){

        if( name == null || name.isBlank() || 0 > gpa || gpa > 4 || id < 0) {
            throw new IllegalArgumentException("Student parameters not valid");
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