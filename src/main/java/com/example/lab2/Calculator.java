package com.example.lab2;

public class Calculator {
    public int Example(int x, int y, int z){
        int result = 0;
        if(x >= 3 && y == 0){
            result = z + x;
        }
        if(z <= 5 || x < z){
            result = result + x;
        }
        else{
            result = result + y;
        }
        return result;
    }
}
