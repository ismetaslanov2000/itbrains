package org.example.schoolSistemi;

import java.util.ArrayList;

public class School {
    ArrayList<Teacher>teachers=new ArrayList<>();
    public void addTeacher(Teacher t){
        teachers.add(t);
    }
    public void removeTeacher(String name){
        for (Teacher t:teachers){
            teachers.remove(name);
        }


    }public void showAllTeachers(){
        for(Teacher t:teachers){
            t.getInfo();
        }


    }
}
