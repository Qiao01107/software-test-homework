package com.example.lab4;
public class Student {

    int i = 0;

    public boolean canVote(int age) {

        i = age;

        if (i <= 0)
            throw new IllegalArgumentException("age should be >=18");

        if (i < 18)
            return false;
        else
            return true;
    }
}