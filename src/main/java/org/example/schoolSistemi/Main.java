package org.example.schoolSistemi;

public class Main {
    public static void main(String[] args) {
        School school=new School();
        school.addTeacher(new Teacher("Aybeniz","Fizika"));
        school.addTeacher(new Teacher("Sevil","Biologiya"));
        school.addTeacher(new Teacher("Inayet","Riyaziyyat"));
        school.addTeacher(new Teacher("Mehriban","Ingilis dili"));

        school.removeTeacher("Aybeniz");
        school.showAllTeachers();



    }

}
