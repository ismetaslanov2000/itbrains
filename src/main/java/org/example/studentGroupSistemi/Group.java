package org.example.studentGroupSistemi;

import java.util.ArrayList;

public class Group {
    ArrayList<Student>students=new ArrayList<>();
    public void addStudent(Student student){
        students.add(student);
    }
    public void showAll(){
        for (Student student:students){
            student.getIngo();
        }

    }
    public double getAverageGrade(){
        double sum=0;
        for (Student student:students) {
            sum += student.getGrade();
        }
        return sum/students.size();


    }



}
