package org.example.studentGroupSistemi;

public class Main {
    public static void main(String[] args) {
        Group group=new Group();
        group.addStudent(new Student("Ismet",87));
        group.addStudent(new Student("Vuqar",84));
        group.addStudent(new Student("Leyla",94));
        group.addStudent(new Student("Vusale",91));

        System.out.println("Telebelerin siyahisi: ");
        System.out.println("---------------------");
        group.showAll();
        System.out.println("---------------------");
        System.out.println("Cemi "+ group.students.size()+" telebe");
        System.out.println("\n-------------------------------");
        System.out.println("Telebelerin umumi ortalama bali:");

        System.out.println(group.getAverageGrade());


    }
}
