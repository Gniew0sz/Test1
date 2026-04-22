package org.example;

import java.util.UUID;

public class Member {
    private UUID id;
    private String fullName;
    private int age;
    private boolean isActive;

    public boolean isActive(){
        return isActive;
    }
    public String getFullName(){
        return fullName;
    }
    public Member(UUID id, String fullName, int age, boolean isActive){
        if(fullName.equals("")) throw new IllegalArgumentException("Invalid name");
        if(age<1) throw new IllegalArgumentException("Wrong age");

        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.isActive = isActive;
    }
    @Override
    public String toString(){
        return "Member{id="+id+"; fullName="+fullName+"; age="+age+"; isActive="+isActive+"}";
    }
}
