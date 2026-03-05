package edu.sdccd.cisc191;

import java.util.*;

public class StudentAnalyzer {
    // Well implemented!!
    static List<Student> filter(List<Student> list, StudentFilter f) {
        List<Student> filterList = new ArrayList<>();
        for (Student s : list) {
           if (f.test(s)){
               filterList.add(s);
           }
        }
        return filterList;
    }

    // Good job!
    static void sort(List<Student> list, Comparator<Student> comp) {
        list.sort(comp);
    }

    // Mostly great!
    static double averageGpa(List<Student> list) {
        double sumOfGpa = 0;
        int validStudents = list.size(); // Keeping track of Students that aren't null.

        for (Student s : list) {
            // Avoids having a null Student instance crash the loop.
            if (s == null) {
                validStudents--;
                continue;
            }

            sumOfGpa += s.getGpa();
        }
        return validStudents == 0? 0.0: sumOfGpa / validStudents;
    }
}