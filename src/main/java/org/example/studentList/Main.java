package org.example.studentList;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> student = new ArrayList<>();
        student.add(new Student("Ismet",25));
        student.add(new Student("Leyla",21));
        student.add(new Student("Vuqar",24));
        student.add(new Student("Vusale",21));

        for (Student s : student){
            s.getInfo();
        }
    }
}
