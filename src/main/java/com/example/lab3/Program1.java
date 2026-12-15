package com.example.lab3;


public class Program1 {

    public int Example(int x, int y, int z) {

        int result = 0;

        if (x >= 3 && y == 0) {
            result = z + x;
        }

        if (z <= 5 || x < z) {
            result = result + x;
        } else {
            result = result + y;
        }

        return result;
    }
}
