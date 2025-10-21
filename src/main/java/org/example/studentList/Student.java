package org.example.studentList;

public class Student {
    String name;
    int age;
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }


    public void getInfo(){
        System.out.println("Telebenin melumati:  " +
                "\nAdi: " +name + ", Yasi: "+ age) ;
    }
}

