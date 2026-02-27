package edu.sdccd.cisc191;

import java.util.*;

public abstract class StudentAnalyzer implements StudentFilter {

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
        double sumOfGpa = 0;
        for (Student s : list) {
            sumOfGpa += s.getGpa();
        }
        return sumOfGpa / list.size();
    }
}