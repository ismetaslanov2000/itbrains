package org.example.schoolSistemi;

public class Teacher {
    String name;
    String subject;


    public Teacher(String name, String subject) {
        this.name = name;
        this.subject = subject;
    }
    public String getName() {
        return name;
    }

    public String getSubject() {
        return subject;
    }


    void getInfo(){
        System.out.println("Muellim: " +name + " Fenn: " +subject);
    }
}
