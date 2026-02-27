package edu.sdccd.cisc191;

import java.util.*;

public class StudentAnalyzer {

    static List<Student> filter(List<Student> list, StudentFilter f) {
        List<Student> filterList = new ArrayList<>();
        for (Student s : list) {
           if( f.test(s)){
               filterList.add(s);
           }
        }
        return filterList;
    }

    static void sort(List<Student> list, Comparator<Student> comp) {
        list.sort(comp);
    }

    static double averageGpa(List<Student> list) {

        if (list.isEmpty()) return 0.0; //Ensures that we don't divide by 0

        double sumOfGpa = 0;
        for (Student s : list) {
            sumOfGpa += s.getGpa();
        }
        return sumOfGpa / list.size();
    }
}