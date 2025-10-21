package org.example.studentGroupSistemi;

public class Student {
    String name;
    double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }

    public void getIngo(){
        System.out.println("Adi: "+getName()+" Bali: "+ getGrade());
    }

}
