package edu.sdccd.cisc191;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student("Damian", 3.5, 101));
        studentList.add(new Student("Tim", 4.0, 102));
        studentList.add(new Student("Jason", 2.5, 103));
        studentList.add(new Student("Cassandra", 3.8, 104));
        studentList.add(new Student("Stephanie", 3.0, 105));
        studentList.add(new Student("Barbara", 4.0, 106));
        studentList.add(new Student("Duke", 3.2, 107));
        studentList.add(new Student("Dick", 3.6, 108));

        System.out.println("Original List");
        for (Student s : studentList) {
            System.out.println(s);
        }
        // Filtering demonstration
        System.out.println("\nFiltered List (Students with GPA higher or equal to 3.5)");

        // Null safety
        List<Student> filteredList =
                StudentAnalyzer.filter(studentList, s -> s != null && s.getGpa() >= 3.5); // Effective lambda use

        for (Student s : filteredList) System.out.println(s);

        // Sorting demonstration
        System.out.println(("\nSorted List (By GPA descending and name Ascending)"));

        List<Student> sortedList = new ArrayList<>(studentList);

        Comparator<Student> comparatorS =
                Comparator.comparingDouble(Student::getGpa).reversed()
                .thenComparing(Student::getName);

        // Null safety
        StudentAnalyzer.sort(sortedList, Comparator.nullsLast(comparatorS));

        for (Student s: sortedList) System.out.println(s);

        // Print average GPA
        System.out.println("\nAverage Gpa:");
        System.out.println(StudentAnalyzer.averageGpa(studentList));
    }
}